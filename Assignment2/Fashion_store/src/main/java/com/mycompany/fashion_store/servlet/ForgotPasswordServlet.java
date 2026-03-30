/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.fashion_store.servlet;

import com.fashion.utils.DBConnection;
import java.io.*;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ForgotPasswordServlet")
public class ForgotPasswordServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String loginId = request.getParameter("login_id");

        out.println("<html><body><h2>Recover Password</h2>");
        if (loginId == null) {
            out.println("<form action='ForgotPasswordServlet' method='get'>");
            out.println("Enter Login ID: <input type='text' name='login_id' required>");
            out.println("<input type='submit' value='Find Question'>");
            out.println("</form>");
        } else {
            try (Connection con = DBConnection.getConnection()) {
                PreparedStatement ps = con.prepareStatement("SELECT password_question FROM user_master WHERE login_id=?");
                ps.setString(1, loginId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    out.println("<form action='ForgotPasswordServlet' method='post'>");
                    out.println("<p>Question: " + rs.getString(1) + "</p>");
                    out.println("Answer: <input type='text' name='p_answer' required>");
                    out.println("<input type='hidden' name='login_id' value='" + loginId + "'>");
                    out.println("<input type='submit' value='Show Password'>");
                    out.println("</form>");
                } else {
                    out.println("User not found!");
                }
            } catch (Exception e) { e.printStackTrace(); }
        }
        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String loginId = request.getParameter("login_id");
        String answer = request.getParameter("p_answer");
        
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT password FROM user_master WHERE login_id=? AND password_answer=?");
            ps.setString(1, loginId);
            ps.setString(2, answer);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                response.getWriter().println("Your Password is: " + rs.getString(1));
            } else {
                response.getWriter().println("Incorrect Answer!");
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}