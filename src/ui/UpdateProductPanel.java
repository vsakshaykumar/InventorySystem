package ui;

import javax.swing.*;
import java.sql.*;
import util.DBConnection;

public class UpdateProductPanel extends JPanel {

    JComboBox<String> box;
    JTextField price, qty;

    public UpdateProductPanel(MainFrame main) {
        setLayout(null);

        box = new JComboBox<>();
        price = new JTextField();
        qty = new JTextField();

        box.setBounds(100, 50, 150, 30);
        price.setBounds(100, 90, 150, 30);
        qty.setBounds(100, 130, 150, 30);

        JButton update = new JButton("Update");
        JButton back = new JButton("Back");

        update.setBounds(100, 170, 100, 30);
        back.setBounds(10, 10, 80, 25);

        add(new JLabel("Product")).setBounds(20, 50, 80, 30);
        add(new JLabel("Price")).setBounds(20, 90, 80, 30);
        add(new JLabel("Qty")).setBounds(20, 130, 80, 30);

        add(box); add(price); add(qty); add(update); add(back);

        update.addActionListener(e -> updateProduct());
        back.addActionListener(e -> main.show("dashboard"));
    }

    //  FIX
    public void loadProducts() {
        try {
            box.removeAllItems(); // IMPORTANT

            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement()
                    .executeQuery("SELECT id,name FROM products");

            while (rs.next()) {
                box.addItem(rs.getInt("id") + " - " + rs.getString("name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateProduct() {
        try {
            Connection con = DBConnection.getConnection();

            String s = (String) box.getSelectedItem();
            int id = Integer.parseInt(s.split(" - ")[0]);

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE products SET price=?,quantity=? WHERE id=?"
            );

            ps.setDouble(1, Double.parseDouble(price.getText()));
            ps.setInt(2, Integer.parseInt(qty.getText()));
            ps.setInt(3, id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}