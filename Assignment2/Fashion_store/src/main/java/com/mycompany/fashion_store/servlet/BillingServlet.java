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

@WebServlet("/BillingServlet")
public class BillingServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        HashMap<Integer, Integer> cart = (HashMap<Integer, Integer>) session.getAttribute("cart");
        String paymentMode = request.getParameter("mode");
        double totalAmount = Double.parseDouble(request.getParameter("total"));

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false); // Start Transaction

            // 1. Insert into order_master
            String orderSql = "INSERT INTO order_master (session_id, payment_mode, total_amount, order_status) VALUES (?, ?, ?, 'PAID')";
            PreparedStatement psOrder = con.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);
            psOrder.setString(1, session.getId());
            psOrder.setString(2, paymentMode);
            psOrder.setDouble(3, totalAmount);
            psOrder.executeUpdate();

            ResultSet rs = psOrder.getGeneratedKeys();
            if (rs.next()) {
                int orderId = rs.getInt(1);

                // 2. Insert into order_details for each cart item
                for (Integer pid : cart.keySet()) {
                    // Get price and discount from product_master first
                    PreparedStatement psProd = con.prepareStatement("SELECT price, discount FROM product_master WHERE product_id=?");
                    psProd.setInt(1, pid);
                    ResultSet rsProd = psProd.executeQuery();
                    if (rsProd.next()) {
                        String detailSql = "INSERT INTO order_details (order_id, product_id, product_price, discount) VALUES (?, ?, ?, ?)";
                        PreparedStatement psDetail = con.prepareStatement(detailSql);
                        psDetail.setInt(1, orderId);
                        psDetail.setInt(2, pid);
                        psDetail.setDouble(3, rsProd.getDouble("price"));
                        psDetail.setDouble(4, rsProd.getDouble("discount"));
                        psDetail.executeUpdate();
                        
                        // 3. Update Stock
                        PreparedStatement psStock = con.prepareStatement("UPDATE product_master SET stock = stock - ? WHERE product_id = ?");
                        psStock.setInt(1, cart.get(pid));
                        psStock.setInt(2, pid);
                        psStock.executeUpdate();
                    }
                }
            }
            con.commit();
            session.removeAttribute("cart"); // Clear cart after order
            response.getWriter().println("<h1>Order Placed! Order ID: " + rs.getInt(1) + "</h1><a href='ShopServlet'>Shop More</a>");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}