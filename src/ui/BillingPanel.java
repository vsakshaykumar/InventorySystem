package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.io.FileWriter;
import java.awt.Desktop;
import java.io.File;
import util.DBConnection;

public class BillingPanel extends JPanel {

    JComboBox<String> productBox;
    JTextField qtyField;
    JLabel totalLabel;

    DefaultTableModel model;
    JTable table;

    double total = 0;

    public BillingPanel(MainFrame main) {

        setLayout(null);

        productBox = new JComboBox<>();
        qtyField = new JTextField();

        JButton addBtn = new JButton("Add to Bill");
        JButton billBtn = new JButton("Generate Bill");
        JButton backBtn = new JButton("Back");

        totalLabel = new JLabel("Total: 0");

        // Table
        model = new DefaultTableModel(
                new String[]{"Product", "Qty", "Price", "Subtotal"}, 0);
        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);

        // Layout
        productBox.setBounds(100, 20, 150, 30);
        qtyField.setBounds(100, 60, 150, 30);
        addBtn.setBounds(270, 20, 120, 30);
        billBtn.setBounds(270, 60, 120, 30);

        sp.setBounds(20, 100, 370, 150);
        totalLabel.setBounds(20, 260, 200, 30);
        backBtn.setBounds(10, 10, 80, 25);

        add(new JLabel("Product")).setBounds(20, 20, 80, 30);
        add(new JLabel("Qty")).setBounds(20, 60, 80, 30);

        add(productBox);
        add(qtyField);
        add(addBtn);
        add(billBtn);
        add(sp);
        add(totalLabel);
        add(backBtn);

        // Actions
        addBtn.addActionListener(e -> addToBill());
        billBtn.addActionListener(e -> generateBill());
        backBtn.addActionListener(e -> main.show("dashboard"));

        loadProducts();
    }

    //  LOAD PRODUCTS INTO DROPDOWN
    public void loadProducts() {
        try {
            productBox.removeAllItems();

            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT id,name FROM products");

            while (rs.next()) {
                productBox.addItem(rs.getInt("id") + " - " + rs.getString("name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  ADD ITEM TO BILL
    private void addToBill() {
        try {
            String selected = (String) productBox.getSelectedItem();
            if (selected == null) return;

            int id = Integer.parseInt(selected.split(" - ")[0]);
            int qty = Integer.parseInt(qtyField.getText());

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT name, price, quantity FROM products WHERE id=?"
            );
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                int stock = rs.getInt("quantity");

                if (stock < qty) {
                    JOptionPane.showMessageDialog(this, "Not enough stock!");
                    return;
                }

                double subtotal = price * qty;

                model.addRow(new Object[]{name, qty, price, subtotal});

                total += subtotal;
                totalLabel.setText("Total: " + total);

                //  UPDATE STOCK
                PreparedStatement ps2 = con.prepareStatement(
                        "UPDATE products SET quantity=? WHERE id=?"
                );
                ps2.setInt(1, stock - qty);
                ps2.setInt(2, id);
                ps2.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  GENERATE BILL (HTML → OPEN → PRINT AS PDF)
    private void generateBill() {
        try {
            String fileName = "bill.html";
            FileWriter fw = new FileWriter(fileName);

            fw.write("<html><body>");

            fw.write("<h2 style='text-align:center;'>INVENTORY BILL</h2>");
            fw.write("<hr>");

            fw.write("<p>Date: " + java.time.LocalDateTime.now() + "</p>");

            fw.write("<table border='1' width='100%' style='border-collapse:collapse;'>");
            fw.write("<tr>");
            fw.write("<th>Product</th>");
            fw.write("<th>Qty</th>");
            fw.write("<th>Price</th>");
            fw.write("<th>Subtotal</th>");
            fw.write("</tr>");

            for (int i = 0; i < model.getRowCount(); i++) {
                fw.write("<tr>");
                fw.write("<td>" + model.getValueAt(i, 0) + "</td>");
                fw.write("<td>" + model.getValueAt(i, 1) + "</td>");
                fw.write("<td>" + model.getValueAt(i, 2) + "</td>");
                fw.write("<td>" + model.getValueAt(i, 3) + "</td>");
                fw.write("</tr>");
            }

            fw.write("</table>");

            fw.write("<h3>Total: " + total + "</h3>");
            fw.write("<p>Thank you for shopping!</p>");

            fw.write("</body></html>");

            fw.close();

            //  OPEN IN BROWSER
            Desktop.getDesktop().browse(new File(fileName).toURI());

            JOptionPane.showMessageDialog(this,
                    "Bill opened!\nPress CTRL + P → Save as PDF");

            // RESET
            model.setRowCount(0);
            total = 0;
            totalLabel.setText("Total: 0");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}