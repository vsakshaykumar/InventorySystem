package ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame {

    JFrame frame;
    CardLayout layout;
    JPanel container;

    // Panels
    DashboardPanel dashboard;
    AddProductPanel add;
    UpdateProductPanel update;
    SellPanel sell;
    StockPanel stock;
    BillingPanel billing;

    public MainFrame() {

        frame = new JFrame("Inventory System");

        layout = new CardLayout();
        container = new JPanel(layout);

        // Initialize panels
        dashboard = new DashboardPanel(this);
        add = new AddProductPanel(this);
        update = new UpdateProductPanel(this);
        sell = new SellPanel(this);
        stock = new StockPanel(this);
        billing = new BillingPanel(this);

        // Add to container
        container.add(dashboard, "dashboard");
        container.add(add, "add");
        container.add(update, "update");
        container.add(sell, "sell");
        container.add(stock, "stock");
        container.add(billing, "billing");

        frame.add(container);

        frame.setSize(420, 420);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        show("dashboard");
    }

    // CENTRAL NAVIGATION + AUTO REFRESH
    public void show(String name) {

        if (name.equals("stock")) {
            stock.loadStock();
        }

        if (name.equals("sell")) {
            sell.loadProducts();
        }

        if (name.equals("update")) {
            update.loadProducts();
        }

        if (name.equals("billing")) {
            billing.loadProducts();
        }

        layout.show(container, name);
    }
}