/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package retailcompanyapp;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.sql.*;

public class RetailCompanyApp extends JFrame {
    private JTextField txtName, txtHomeAddr, txtHomePhone, txtBusAddr, txtBusPhone, 
                       txtFax, txtCell, txtPager, txtChildren, txtIncome, txtPhoto;
    private JComboBox<String> cbMarital;
    private JButton btnAdd, btnSave, btnDelete, btnFind, btnPrev, btnNext, btnAvg, btnBrowse;

    private Connection con;
    private Statement stmt;
    private ResultSet rs;

    public RetailCompanyApp() {
        setTitle("Retail Customer Management System");
        setSize(750, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initDB();
        initUI();
        
        if (con != null) {
            loadData();
        }
    }

    private void initUI() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Initialize components
        txtName = new JTextField(20);
        txtHomeAddr = new JTextField(20);
        txtHomePhone = new JTextField(20);
        txtBusAddr = new JTextField(20);
        txtBusPhone = new JTextField(20);
        txtFax = new JTextField(20);
        txtCell = new JTextField(20);
        txtPager = new JTextField(20);
        cbMarital = new JComboBox<>(new String[]{"Single", "Married", "Divorced", "Widowed"});
        txtChildren = new JTextField(20);
        txtIncome = new JTextField(20);
        txtPhoto = new JTextField(15);
        txtPhoto.setEditable(false); // Only allow updates via browse
        btnBrowse = new JButton("Upload Photo");

        String[] labels = {"Name:", "Home Address:", "Home Phone:", "Business Address:", 
                           "Business Phone:", "Fax:", "Cellular:", "Pager:", 
                           "Marital Status:", "No of Children:", "Annual Income:", "Photo Path:"};
        
        Component[] components = {txtName, txtHomeAddr, txtHomePhone, txtBusAddr, txtBusPhone, 
                                  txtFax, txtCell, txtPager, cbMarital, txtChildren, txtIncome};

        // Add standard fields
        int i = 0;
        for (; i < components.length; i++) {
            gbc.gridx = 0; gbc.gridy = i;
            formPanel.add(new JLabel(labels[i]), gbc);
            gbc.gridx = 1;
            formPanel.add(components[i], gbc);
        }

        // Add Photo Path field with Browse button
        gbc.gridx = 0; gbc.gridy = i;
        formPanel.add(new JLabel(labels[i]), gbc);
        
        JPanel photoPanel = new JPanel(new BorderLayout(5, 0));
        photoPanel.add(txtPhoto, BorderLayout.CENTER);
        photoPanel.add(btnBrowse, BorderLayout.EAST);
        
        gbc.gridx = 1;
        formPanel.add(photoPanel, gbc);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        btnAdd = new JButton("Add New");
        btnSave = new JButton("Save");
        btnDelete = new JButton("Delete");
        btnFind = new JButton("Find (by Name)");
        btnPrev = new JButton("<< Previous");
        btnNext = new JButton("Next >>");
        btnAvg = new JButton("Avg Salary (Married)");

        btnPanel.add(btnAdd); btnPanel.add(btnSave); btnPanel.add(btnDelete); btnPanel.add(btnFind);
        btnPanel.add(btnPrev); btnPanel.add(btnNext); btnPanel.add(btnAvg);

        add(new JScrollPane(formPanel), BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        // Listeners
        btnNext.addActionListener(e -> navigate(true));
        btnPrev.addActionListener(e -> navigate(false));
        btnSave.addActionListener(e -> saveRecord());
        btnAdd.addActionListener(e -> clearFields());
        btnAvg.addActionListener(e -> callAvgProcedure());
        btnDelete.addActionListener(e -> deleteRecord());
        btnFind.addActionListener(e -> findRecord());
        btnBrowse.addActionListener(e -> uploadFile());
    }

    private void initDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/RetailDB", "root", "root");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Connection Failed: " + e.getMessage());
        }
    }

    private void loadData() {
        try {
            stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs = stmt.executeQuery("SELECT * FROM Customers");
            if (rs.next()) populateFields();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // FIXED: Now displays ALL details from the table
    private void populateFields() throws SQLException {
        txtName.setText(rs.getString("name"));
        txtHomeAddr.setText(rs.getString("home_address"));
        txtHomePhone.setText(rs.getString("home_phone"));
        txtBusAddr.setText(rs.getString("bus_address"));
        txtBusPhone.setText(rs.getString("bus_phone"));
        txtFax.setText(rs.getString("fax"));
        txtCell.setText(rs.getString("cell_phone"));
        txtPager.setText(rs.getString("pager"));
        cbMarital.setSelectedItem(rs.getString("marital_status"));
        txtChildren.setText(String.valueOf(rs.getInt("no_of_children")));
        txtIncome.setText(String.valueOf(rs.getDouble("annual_income")));
        txtPhoto.setText(rs.getString("photo_path"));
    }

    // NEW: File Upload Facility
    private void uploadFile() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File f = chooser.getSelectedFile();
            txtPhoto.setText(f.getAbsolutePath());
        }
    }

    private void navigate(boolean forward) {
        try {
            if (rs == null) return;
            if (forward ? rs.next() : rs.previous()) {
                populateFields();
            } else {
                if (forward) rs.last(); else rs.first();
                JOptionPane.showMessageDialog(this, "No more records.");
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private void saveRecord() {
        String sql = "INSERT INTO Customers (name, home_address, home_phone, bus_address, bus_phone, fax, cell_phone, pager, marital_status, no_of_children, annual_income, photo_path) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, txtName.getText());
            pst.setString(2, txtHomeAddr.getText());
            pst.setString(3, txtHomePhone.getText());
            pst.setString(4, txtBusAddr.getText());
            pst.setString(5, txtBusPhone.getText());
            pst.setString(6, txtFax.getText());
            pst.setString(7, txtCell.getText());
            pst.setString(8, txtPager.getText());
            pst.setString(9, cbMarital.getSelectedItem().toString());
            pst.setInt(10, Integer.parseInt(txtChildren.getText()));
            pst.setDouble(11, Double.parseDouble(txtIncome.getText()));
            pst.setString(12, txtPhoto.getText());
            
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Record Saved!");
            loadData(); 
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void findRecord() {
        String searchName = JOptionPane.showInputDialog(this, "Enter Customer Name:");
        if (searchName == null) return;
        try {
            PreparedStatement pst = con.prepareStatement("SELECT * FROM Customers WHERE name LIKE ?");
            pst.setString(1, "%" + searchName + "%");
            ResultSet findRs = pst.executeQuery();
            if (findRs.next()) {
                // Update text fields with found data
                txtName.setText(findRs.getString("name"));
                txtHomeAddr.setText(findRs.getString("home_address"));
                txtHomePhone.setText(findRs.getString("home_phone"));
                txtBusAddr.setText(findRs.getString("bus_address"));
                txtBusPhone.setText(findRs.getString("bus_phone"));
                txtFax.setText(findRs.getString("fax"));
                txtCell.setText(findRs.getString("cell_phone"));
                txtPager.setText(findRs.getString("pager"));
                cbMarital.setSelectedItem(findRs.getString("marital_status"));
                txtChildren.setText(findRs.getString("no_of_children"));
                txtIncome.setText(findRs.getString("annual_income"));
                txtPhoto.setText(findRs.getString("photo_path"));
            } else {
                JOptionPane.showMessageDialog(this, "No customer found with that name.");
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private void deleteRecord() {
        try {
            if (rs != null) {
                rs.deleteRow();
                JOptionPane.showMessageDialog(this, "Deleted!");
                loadData();
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private void callAvgProcedure() {
        try (CallableStatement cstmt = con.prepareCall("{call GetAvgMarriedIncome(?)}")) {
            cstmt.registerOutParameter(1, java.sql.Types.DECIMAL);
            cstmt.execute();
            double avg = cstmt.getDouble(1);
            JOptionPane.showMessageDialog(this, "Average Annual Salary (Married): $" + avg);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Procedure Error: " + e.getMessage());
        }
    }

    private void clearFields() {
        txtName.setText(""); txtHomeAddr.setText(""); txtHomePhone.setText("");
        txtBusAddr.setText(""); txtBusPhone.setText(""); txtFax.setText("");
        txtCell.setText(""); txtPager.setText(""); txtChildren.setText("0");
        txtIncome.setText("0.0"); txtPhoto.setText("");
        txtName.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RetailCompanyApp().setVisible(true));
    }
}