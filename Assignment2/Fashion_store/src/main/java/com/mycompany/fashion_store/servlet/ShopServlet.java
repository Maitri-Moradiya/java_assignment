package com.mycompany.fashion_store.servlet;

import com.fashion.utils.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.HashMap;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ShopServlet")
public class ShopServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        HttpSession session = request.getSession();

        // Initialize Cart in Session if it doesn't exist
        HashMap<Integer, Integer> cart = (HashMap<Integer, Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new HashMap<>();
            session.setAttribute("cart", cart);
        }

        out.println("<html><head><title>Fashion Store - Shop</title></head><body>");
        
        out.println("<nav style='background:#333; color:white; padding:10px; margin-bottom:20px;'>");
        out.println("<b>Fashion Store</b> | ");
        out.println("<a href='ShopServlet' style='color:white;'>Shop Items</a> | ");
        out.println("<a href='EditProfileServlet' style='color:white;'>Edit Profile</a> | ");
        out.println("<a href='ViewCartServlet' style='color:white;'>My Cart</a> | ");
        out.println("</nav>");
    
        out.println("<h2>Welcome, " + session.getAttribute("user") + "!</h2>");
        out.println("<a href='ViewCartServlet'>View Shopping Cart (" + cart.size() + " items)</a> | ");

        try (Connection con = DBConnection.getConnection()) {
            // Fetch Products
            String sql = "SELECT * FROM product_master WHERE stock > 0";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            out.println("<div style='display: flex; flex-wrap: wrap;'>");
            while (rs.next()) {
                int pid = rs.getInt("product_id");
                String name = rs.getString("product_name");
                double price = rs.getDouble("price");
                double disc = rs.getDouble("discount");

                out.println("<div style='border:1px solid #000; margin:10px; padding:10px; width:200px;'>");
                out.println("<h3>" + name + "</h3>");
                out.println("<p>Price: " + price + "</p>");
                out.println("<p>Discount: " + disc + "%</p>");
                out.println("<form action='ShopServlet' method='post'>");
                out.println("<input type='hidden' name='pid' value='" + pid + "'>");
                out.println("Qty: <input type='number' name='qty' value='1' min='1' style='width:40px;'>");
                out.println("<input type='submit' value='Add to Cart'>");
                out.println("</form>");
                out.println("</div>");
            }
            out.println("</div>");

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int pid = Integer.parseInt(request.getParameter("pid"));
        int qty = Integer.parseInt(request.getParameter("qty"));

        HttpSession session = request.getSession();
        HashMap<Integer, Integer> cart = (HashMap<Integer, Integer>) session.getAttribute("cart");

        // Update cart: if item exists, add to qty; else add new item
        cart.put(pid, cart.getOrDefault(pid, 0) + qty);

        response.sendRedirect("ShopServlet");
    }
}