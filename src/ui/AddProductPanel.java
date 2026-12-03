package ui;

import javax.swing.*;
import java.sql.*;
import util.DBConnection;

public class AddProductPanel extends JPanel {

    public AddProductPanel(MainFrame main) {
        setLayout(null);

        JTextField name = new JTextField();
        JTextField price = new JTextField();
        JTextField qty = new JTextField();

        name.setBounds(100, 50, 150, 30);
        price.setBounds(100, 90, 150, 30);
        qty.setBounds(100, 130, 150, 30);

        JButton add = new JButton("Add");
        JButton back = new JButton("Back");

        add.setBounds(100, 170, 100, 30);
        back.setBounds(10, 10, 80, 25);

        add(new JLabel("Name")).setBounds(20, 50, 80, 30);
        add(new JLabel("Price")).setBounds(20, 90, 80, 30);
        add(new JLabel("Qty")).setBounds(20, 130, 80, 30);

        add(name); add(price); add(qty); add(add); add(back);

        add.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO products(name,price,quantity) VALUES(?,?,?)"
                );
                ps.setString(1, name.getText());
                ps.setDouble(2, Double.parseDouble(price.getText()));
                ps.setInt(3, Integer.parseInt(qty.getText()));
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Added");
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        back.addActionListener(e -> main.show("dashboard"));
    }
}