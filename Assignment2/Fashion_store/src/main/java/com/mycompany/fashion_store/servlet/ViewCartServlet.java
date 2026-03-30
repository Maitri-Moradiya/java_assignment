/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.fashion_store.servlet;

import com.fashion.utils.DBConnection;
import java.io.*;
import java.sql.*;
import java.util.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ViewCartServlet")
public class ViewCartServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession();
        HashMap<Integer, Integer> cart = (HashMap<Integer, Integer>) session.getAttribute("cart");

        out.println("<html><body><h2>Your Shopping Cart</h2>");
        if (cart == null || cart.isEmpty()) {
            out.println("<p>Your cart is empty! <a href='ShopServlet'>Go Shop</a></p>");
        } else {
            out.println("<table border='1'><tr><th>Product</th><th>Price</th><th>Qty</th><th>Subtotal</th><th>Action</th></tr>");
            double total = 0;
            try (Connection con = DBConnection.getConnection()) {
                for (Integer pid : cart.keySet()) {
                    PreparedStatement ps = con.prepareStatement("SELECT * FROM product_master WHERE product_id=?");
                    ps.setInt(1, pid);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        double price = rs.getDouble("price");
                        int qty = cart.get(pid);
                        double sub = price * qty;
                        total += sub;
                        out.println("<tr><td>" + rs.getString("product_name") + "</td>");
                        out.println("<td>" + price + "</td><td>" + qty + "</td><td>" + sub + "</td>");
                        out.println("<td><a href='RemoveFromCart?pid=" + pid + "'>Remove</a></td></tr>");
                    }
                }
            } catch (Exception e) { e.printStackTrace(); }
            out.println("</table><h3>Total Bill: " + total + "</h3>");
            out.println("<form action='BillingServlet' method='post'>");
            out.println("Payment Mode: <select name='mode'><option>Cash</option><option>Card</option></select>");
            out.println("<input type='hidden' name='total' value='" + total + "'>");
            out.println("<input type='submit' value='Place Order & Generate Bill'>");
            out.println("</form>");
        }
        out.println("<br><a href='ShopServlet'>Continue Shopping</a></body></html>");
    }
}