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

@WebServlet("/EditProfileServlet")
public class EditProfileServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        int userId = (Integer) session.getAttribute("user_id");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM user_master WHERE user_id=?");
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                out.println("<h2>Edit Your Profile</h2>");
                out.println("<form action='EditProfileServlet' method='post'>");
                out.println("Username: <input type='text' name='username' value='"+rs.getString("username")+"'><br>");
                out.println("Email: <input type='email' name='email' value='"+rs.getString("email")+"'><br>");
                out.println("Phone: <input type='text' name='phone' value='"+rs.getString("phone")+"'><br>");
                out.println("Address: <textarea name='address'>"+rs.getString("address")+"</textarea><br>");
                out.println("<input type='submit' value='Update Profile'>");
                out.println("</form>");
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        int userId = (Integer) session.getAttribute("user_id");
        
        try (Connection con = DBConnection.getConnection()) {
            String sql = "UPDATE user_master SET username=?, email=?, phone=?, address=? WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, request.getParameter("username"));
            ps.setString(2, request.getParameter("email"));
            ps.setString(3, request.getParameter("phone"));
            ps.setString(4, request.getParameter("address"));
            ps.setInt(5, userId);
            ps.executeUpdate();
            response.sendRedirect("ShopServlet?msg=Profile Updated!");
        } catch (Exception e) { e.printStackTrace(); }
    }
}