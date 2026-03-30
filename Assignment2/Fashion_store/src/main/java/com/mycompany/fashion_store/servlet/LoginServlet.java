package com.mycompany.fashion_store.servlet;

import com.fashion.utils.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    // 1. doGet displays the Login Form
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<html><head><title>Fashion Store - Login</title></head><body>");
            out.println("<h2>Login to Your Account</h2>");

            // Display messages (like registration success or login errors)
            String msg = request.getParameter("msg");
            if (msg != null) {
                out.println("<p style='color:green;'><b>" + msg + "</b></p>");
            }
            String error = request.getParameter("error");
            if (error != null) {
                out.println("<p style='color:red;'><b>" + error + "</b></p>");
            }

            out.println("<form action='LoginServlet' method='post'>");
            out.println("Login ID: <input type='text' name='login_id' required><br><br>");
            out.println("Password: <input type='password' name='password' required><br><br>");
            out.println("<input type='submit' value='Login'>");
            out.println("</form>");
            
            out.println("<p>New user? <a href='RegisterServlet'>Register here</a></p>");
            out.println("<p><a href='ForgotPasswordServlet'>Forgot Password?</a></p>");
            out.println("</body></html>");
        }
    }

    // 2. doPost validates the user against the Database
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String loginId = request.getParameter("login_id");
        String pass = request.getParameter("password");

        try (Connection con = DBConnection.getConnection()) {
            // Check if the user exists with this login_id and password
            String sql = "SELECT * FROM user_master WHERE login_id = ? AND password = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, loginId);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // SUCCESS: User found
                HttpSession session = request.getSession();
                
                // Store the username or user_id in the session
                session.setAttribute("user", rs.getString("username"));
                session.setAttribute("user_id", rs.getInt("user_id"));

                // Redirect to the Shop or Home Page
                response.sendRedirect("ShopServlet");
            } else {
                // FAILURE: Wrong credentials
                response.sendRedirect("LoginServlet?error=Invalid Login ID or Password");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("LoginServlet?error=Server Error: " + e.getMessage());
        }
    }
}