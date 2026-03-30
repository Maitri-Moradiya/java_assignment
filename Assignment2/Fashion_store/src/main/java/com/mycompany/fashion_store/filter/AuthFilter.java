package com.mycompany.fashion_store.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

// Protects the shop and admin pages
@WebFilter(urlPatterns = {"/ShopServlet", "/AdminServlet", "/CategoryServlet", "/ProductServlet"})
public class AuthFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        // If no session exists or user attribute is missing, redirect to login
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("LoginServlet?error=Unauthorized Access. Please Login.");
        } else {
            chain.doFilter(request, response);
        }
    }
}