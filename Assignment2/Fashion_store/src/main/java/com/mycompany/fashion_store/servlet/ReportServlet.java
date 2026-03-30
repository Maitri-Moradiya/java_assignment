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

@WebServlet("/ReportServlet")
public class ReportServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<html><head><title>Admin Reports</title></head><body>");
        out.println("<h1>Fashion Store Administrative Reports</h1>");

        try (Connection con = DBConnection.getConnection()) {
            
            out.println("<h2>1. Current Stock Report</h2>");
            out.println("<table border='1'><tr><th>ID</th><th>Product Name</th><th>Price</th><th>Current Stock</th></tr>");
            
            String stockSql = "SELECT product_id, product_name, price, stock FROM product_master";
            PreparedStatement ps1 = con.prepareStatement(stockSql);
            ResultSet rs1 = ps1.executeQuery();
            
            while (rs1.next()) {
                out.println("<tr><td>" + rs1.getInt(1) + "</td><td>" + rs1.getString(2) + 
                            "</td><td>" + rs1.getDouble(3) + "</td><td>" + rs1.getInt(4) + "</td></tr>");
            }
            out.println("</table>");

            
            out.println("<h2>2. Frequent Visitors (> 5 Visits)</h2>");
            out.println("<table border='1'><tr><th>Session ID</th><th>Total Visits</th></tr>");
            
           
            String visitSql = "SELECT session_id, COUNT(*) as visit_count FROM order_master " +
                              "GROUP BY session_id HAVING visit_count > 5";
            
            PreparedStatement ps2 = con.prepareStatement(visitSql);
            ResultSet rs2 = ps2.executeQuery();
            
            boolean found = false;
            while (rs2.next()) {
                found = true;
                out.println("<tr><td>" + rs2.getString("session_id") + "</td><td>" + 
                            rs2.getInt("visit_count") + "</td></tr>");
            }
            
            if (!found) {
                out.println("<tr><td colspan='2'>No clients have visited more than 5 times yet.</td></tr>");
            }
            out.println("</table>");

        } catch (Exception e) {
            out.println("<p style='color:red;'>Error generating reports: " + e.getMessage() + "</p>");
        }
        
        out.println("<br><br><a href='index.html'>Back to Admin Home</a>");
        out.println("</body></html>");
    }
}