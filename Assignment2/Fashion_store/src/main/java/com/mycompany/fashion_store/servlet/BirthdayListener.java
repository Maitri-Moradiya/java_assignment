/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.fashion_store.servlet;

import com.fashion.utils.DBConnection;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
import java.sql.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@WebListener
public class BirthdayListener implements ServletContextListener {

    private ScheduledExecutorService scheduler;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // Create a scheduler that runs every 24 hours
        scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.scheduleAtFixedRate(() -> {
            checkAndSendBirthdayEmails();
        }, 0, 1, TimeUnit.DAYS);
    }

    private void checkAndSendBirthdayEmails() {
        // Query to find users whose birthday (Month and Day) is TODAY
        String sql = "SELECT username, email FROM user_master " +
                     "WHERE Month(dob) = Month(CURDATE()) AND Day(dob) = Day(CURDATE())";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String name = rs.getString("username");
                String email = rs.getString("email");
                
                // Logic to send email (System.out used as placeholder for JavaMail API)
                System.out.println("Sending Birthday Email to: " + name + " at " + email);
                // Here you would call your JavaMail utility: 
                // MailUtil.sendMail(email, "Happy Birthday!", "Dear " + name + ", Happy Birthday from Fashion Store!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        if (scheduler != null) {
            scheduler.shutdownNow();
        }
    }
}