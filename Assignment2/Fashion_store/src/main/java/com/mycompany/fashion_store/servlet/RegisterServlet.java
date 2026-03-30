package com.mycompany.fashion_store.servlet;

import com.fashion.utils.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<html><head><title>User Registration</title></head><body>");
            out.println("<h2>Fashion Store - New User Registration</h2>");
            
            String error = request.getParameter("error");
            if (error != null) {
                out.println("<p style='color:red;'><b>Error: " + error + "</b></p>");
            }

            out.println("<form action='RegisterServlet' method='post' style='line-height: 2.0;'>");
            
            // Basic Login Info
            out.println("Username: <input type='text' name='username' required><br>");
            out.println("Login ID: <input type='text' name='login_id' required><br>");
            out.println("Password: <input type='password' name='password' required><br>");
            
            // Password Recovery Info
            out.println("Security Question: <input type='text' name='p_question' required><br>");
            out.println("Security Answer: <input type='text' name='p_answer' required><br>");
            
            // Personal & Contact Info
            out.println("Email: <input type='email' name='email'><br>");
            out.println("Phone: <input type='text' name='phone'><br>");
            out.println("Date of Birth: <input type='date' name='dob' required><br>");
            
            // Address Info
            out.println("Address: <textarea name='address'></textarea><br>");
            out.println("City: <input type='text' name='city'> ");
            out.println("State: <input type='text' name='state'><br>");
            out.println("Country: <input type='text' name='country'> ");
            out.println("PIN: <input type='text' name='pin'><br>");
            
            // Kaptcha Section
            out.println("<div style='border:1px solid #ccc; padding:10px; width:200px; margin-top:10px;'>");
            out.println("<img src='kaptcha.jpg' alt='captcha'><br>");
            out.println("<input type='text' name='user_captcha' placeholder='Enter Code' required>");
            out.println("</div><br>");
            
            out.println("<input type='submit' value='Register'>");
            out.println("</form></body></html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        String expectedCaptcha = (String) session.getAttribute("captcha_key");
        String actualCaptcha = request.getParameter("user_captcha");

        // 1. Verify Kaptcha
        if (expectedCaptcha == null || !expectedCaptcha.equals(actualCaptcha)) {
            response.sendRedirect("RegisterServlet?error=Captcha Mismatch");
            return;
        }

        // 2. Database Insertion
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO user_master (username, login_id, password, password_question, "
                       + "password_answer, email, phone, address, city, state, country, pin, dob) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, request.getParameter("username"));
            ps.setString(2, request.getParameter("login_id"));
            ps.setString(3, request.getParameter("password"));
            ps.setString(4, request.getParameter("p_question"));
            ps.setString(5, request.getParameter("p_answer"));
            ps.setString(6, request.getParameter("email"));
            ps.setString(7, request.getParameter("phone"));
            ps.setString(8, request.getParameter("address"));
            ps.setString(9, request.getParameter("city"));
            ps.setString(10, request.getParameter("state"));
            ps.setString(11, request.getParameter("country"));
            ps.setString(12, request.getParameter("pin"));
            ps.setString(13, request.getParameter("dob")); // Date in YYYY-MM-DD format

            int result = ps.executeUpdate();
            if (result > 0) {
                response.setContentType("text/html");
                response.getWriter().println("<h1>Registration Successful!</h1><a href='LoginServlet'>Go to Login</a>");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("RegisterServlet?error=Registration Failed: " + e.getMessage());
        }
    }
}