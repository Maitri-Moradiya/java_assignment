package com.mycompany.fashion_store.servlet; // Make sure this matches your package

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

@WebServlet(name = "KaptchaServlet", urlPatterns = {"/kaptcha.jpg"})
public class KaptchaServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. IMPORTANT: Change content type from "text/html" to "image/jpeg"
        response.setContentType("image/jpeg");

        // 2. Kaptcha Logic
        int width = 150;
        int height = 50;
        BufferedImage bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = bufferedImage.createGraphics();

        // Draw Background
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, width, height);

        // Generate Random Code
        String captchaCode = String.valueOf((int)(Math.random() * 90000) + 10000);
        
        // Save in Session for verification
        HttpSession session = request.getSession();
        session.setAttribute("captcha_key", captchaCode);

        // Draw Text
        g2d.setColor(Color.RED);
        g2d.setFont(new Font("Arial", Font.BOLD, 30));
        g2d.drawString(captchaCode, 30, 35);

        g2d.dispose();

        // Write the image to the response output stream
        ImageIO.write(bufferedImage, "jpg", response.getOutputStream());
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods.">
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Captcha Image Generator";
    }// </editor-fold>

}