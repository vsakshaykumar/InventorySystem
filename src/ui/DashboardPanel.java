package ui;

import javax.swing.*;

public class DashboardPanel extends JPanel {

    public DashboardPanel(MainFrame main) {

        setLayout(null);

        JLabel title = new JLabel("Admin Dashboard");
        title.setBounds(120, 10, 200, 30);

        JButton addBtn = new JButton("Add Product");
        JButton updateBtn = new JButton("Update Product");
        JButton stockBtn = new JButton("View Stock");
        JButton sellBtn = new JButton("Sell Product");
        JButton billBtn = new JButton("Billing");

        // Button positions
        addBtn.setBounds(100, 60, 200, 30);
        updateBtn.setBounds(100, 100, 200, 30);
        stockBtn.setBounds(100, 140, 200, 30);
        sellBtn.setBounds(100, 180, 200, 30);
        billBtn.setBounds(100, 220, 200, 30);

        // Add components
        add(title);
        add(addBtn);
        add(updateBtn);
        add(stockBtn);
        add(sellBtn);
        add(billBtn);

        // Button actions
        addBtn.addActionListener(e -> main.show("add"));
        updateBtn.addActionListener(e -> main.show("update"));
        stockBtn.addActionListener(e -> main.show("stock"));
        sellBtn.addActionListener(e -> main.show("sell"));
        billBtn.addActionListener(e -> main.show("billing"));
    }
}