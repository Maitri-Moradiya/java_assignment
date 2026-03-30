/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.fashion_store.servlet;

import com.fashion.utils.DBConnection;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ShopSessionListener implements HttpSessionListener {
    @Override
    public void sessionCreated(HttpSessionEvent se) {
        String sid = se.getSession().getId();
        try (Connection con = DBConnection.getConnection()) {
            // Recording the visitor session into the existing order_master table
            String sql = "INSERT INTO order_master (session_id, order_status, total_amount) VALUES (?, 'VISITED', 0)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, sid);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Listener Error: " + e.getMessage());
        }
    }
}