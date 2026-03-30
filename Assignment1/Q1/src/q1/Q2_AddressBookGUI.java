/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package q1;

/**
 *
 * @author root
 */

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Q2_AddressBookGUI extends JFrame {
   
    private ArrayList<Q2_person> addressList = new ArrayList<>();
    

    private DefaultListModel<Q2_person> listModel = new DefaultListModel<>();
    private JList<Q2_person> displayList = new JList<>(listModel);
    
    private JTextField[] fields = new JTextField[8];
    private String[] labels = {"Name:", "Home Addr:", "Home Phone:", "Biz Addr:", 
                               "Biz Phone:", "Fax:", "Cell:", "Pager:"};

    public Q2_AddressBookGUI() {
        setTitle("Address Book (No Database)");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        
        JPanel formPanel = new JPanel(new GridLayout(8, 2, 5, 5));
        for (int i = 0; i < 8; i++) {
            formPanel.add(new JLabel(labels[i]));
            fields[i] = new JTextField();
            formPanel.add(fields[i]);
        }
        add(formPanel, BorderLayout.CENTER);

        
        JScrollPane scrollPane = new JScrollPane(displayList);
        scrollPane.setPreferredSize(new Dimension(200, 0));
        add(scrollPane, BorderLayout.WEST);

        
        JPanel btnPanel = new JPanel();
        JButton btnAdd = new JButton("Add");
        JButton btnDelete = new JButton("Delete");
        JButton btnFind = new JButton("Find");

        btnPanel.add(btnAdd);
        btnPanel.add(btnDelete);
        btnPanel.add(btnFind);
        add(btnPanel, BorderLayout.SOUTH);

        
        
        
        btnAdd.addActionListener(e -> {
            Q2_person p = new Q2_person(fields[0].getText(), fields[1].getText(), fields[2].getText(),
                                  fields[3].getText(), fields[4].getText(), fields[5].getText(),
                                  fields[6].getText(), fields[7].getText());
            addressList.add(p);
            listModel.addElement(p);
            clearFields();
        });

        
        btnDelete.addActionListener(e -> {
            int index = displayList.getSelectedIndex();
            if (index != -1) {
                addressList.remove(index);
                listModel.remove(index);
            } else {
                JOptionPane.showMessageDialog(this, "Select a person to delete.");
            }
        });

        
        btnFind.addActionListener(e -> {
            String nameToSearch = JOptionPane.showInputDialog("Enter name to find:");
            boolean found = false;
            for (Q2_person p : addressList) {
                if (p.getName().equalsIgnoreCase(nameToSearch)) {
                    JOptionPane.showMessageDialog(this, "Found! Cell: " + p.getCell());
                    found = true;
                    break;
                }
            }
            if (!found) JOptionPane.showMessageDialog(this, "Not found.");
        });
    }

    private void clearFields() {
        for (JTextField f : fields) f.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Q2_AddressBookGUI().setVisible(true));
    }
    
}
