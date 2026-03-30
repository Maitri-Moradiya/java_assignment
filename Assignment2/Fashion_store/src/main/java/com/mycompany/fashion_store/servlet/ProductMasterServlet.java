package com.mycompany.fashion_store.servlet;

import com.fashion.utils.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ProductMasterServlet")
public class ProductMasterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<html><head><title>Admin - Product Master</title></head><body>");
            out.println("<h2>Manage Products</h2>");

            // Handle Delete Action
            String action = request.getParameter("action");
            if ("delete".equals(action)) {
                deleteProduct(request.getParameter("id"));
            }

            // 1. Data Entry Form
            out.println("<fieldset><legend>Add New Product</legend>");
            out.println("<form action='ProductMasterServlet' method='post'>");
            out.println("Name: <input type='text' name='pname' required> ");
            out.println("Price: <input type='number' name='price' step='0.01' required> ");
            out.println("Stock: <input type='number' name='stock' required><br><br>");
            out.println("Category ID: <input type='number' name='cat_id' required> ");
            out.println("Unit: <input type='text' name='unit' placeholder='pcs/kg'> ");
            out.println("<input type='submit' value='Add Product'>");
            out.println("</form></fieldset><br>");

            // 2. Display Product Table
            out.println("<table border='1' cellpadding='10'><tr>");
            out.println("<th>ID</th><th>Name</th><th>Price</th><th>Stock</th><th>Category</th><th>Action</th></tr>");

            try (Connection con = DBConnection.getConnection()) {
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM product_master");
                while (rs.next()) {
                    out.println("<tr>");
                    out.println("<td>" + rs.getInt("product_id") + "</td>");
                    out.println("<td>" + rs.getString("product_name") + "</td>");
                    out.println("<td>" + rs.getDouble("price") + "</td>");
                    out.println("<td>" + rs.getInt("stock") + "</td>");
                    out.println("<td>" + rs.getInt("category_id") + "</td>");
                    out.println("<td><a href='ProductMasterServlet?action=delete&id=" + rs.getInt("product_id") + "'>Delete</a></td>");
                    out.println("</tr>");
                }
            } catch (Exception e) {
                out.println("Error: " + e.getMessage());
            }

            out.println("</table><br><a href='index.html'>Back to Dashboard</a></body></html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("pname");
        double price = Double.parseDouble(request.getParameter("price"));
        int stock = Integer.parseInt(request.getParameter("stock"));
        int catId = Integer.parseInt(request.getParameter("cat_id"));
        String unit = request.getParameter("unit");

        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO product_master (product_name, price, stock, category_id, unit) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, stock);
            ps.setInt(4, catId);
            ps.setString(5, unit);
            ps.executeUpdate();
            response.sendRedirect("ProductMasterServlet");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void deleteProduct(String id) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM product_master WHERE product_id = ?");
            ps.setString(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}