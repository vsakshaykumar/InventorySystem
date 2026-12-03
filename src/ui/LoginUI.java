package ui;

import javax.swing.*;
import java.sql.*;
import util.DBConnection;

public class LoginUI {

    public LoginUI() {

        JFrame frame = new JFrame("Login");
        frame.setLayout(null);
        frame.setSize(320, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(20, 50, 80, 30);

        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(20, 100, 80, 30);

        JTextField userField = new JTextField();
        userField.setBounds(100, 50, 150, 30);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(100, 100, 150, 30);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(100, 150, 100, 30);

        JLabel msg = new JLabel();
        msg.setBounds(50, 185, 220, 25);

        frame.add(userLabel);
        frame.add(passLabel);
        frame.add(userField);
        frame.add(passField);
        frame.add(loginBtn);
        frame.add(msg);

        loginBtn.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();

                String username = userField.getText().trim();
                String password = new String(passField.getPassword()).trim();

                PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM users WHERE username=? AND password=?"
                );

                ps.setString(1, username);
                ps.setString(2, password);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    frame.dispose();
                    new MainFrame();   // opens dashboard after login
                } else {
                    msg.setText("Invalid login!");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                msg.setText("Database error!");
            }
        });

        frame.setVisible(true);
    }
}