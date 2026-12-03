package ui;

import service.InventoryService;
import model.Product;
import exception.OutOfStockException;
import util.FileUtil;

import javax.swing.*;
import java.awt.event.*;

public class MainUI {
    private InventoryService service = new InventoryService();

    public MainUI() {
        JFrame frame = new JFrame("Inventory System");

        JLabel idLabel = new JLabel("Product ID:");
        idLabel.setBounds(30, 30, 100, 30);
        JTextField idField = new JTextField();
        idField.setBounds(130, 30, 150, 30);

        JLabel qtyLabel = new JLabel("Quantity:");
        qtyLabel.setBounds(30, 70, 100, 30);
        JTextField qtyField = new JTextField();
        qtyField.setBounds(130, 70, 150, 30);

        JButton sellBtn = new JButton("Sell");
        sellBtn.setBounds(100, 120, 100, 30);

        JLabel result = new JLabel();
        result.setBounds(30, 160, 300, 30);

        // Sample products
        service.addProduct(new Product(1, "Pen", 50, 10));
        service.addProduct(new Product(2, "Book", 30, 50));

        sellBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    int qty = Integer.parseInt(qtyField.getText());

                    double total = service.sellProduct(id, qty);

                    String saleData = "Product ID: " + id + " Qty: " + qty + " Total: " + total;
                    FileUtil.writeSale(saleData);

                    result.setText("Total Bill: ₹" + total);

                } catch (OutOfStockException ex) {
                    result.setText(ex.getMessage());
                }
            }
        });

        frame.add(idLabel);
        frame.add(idField);
        frame.add(qtyLabel);
        frame.add(qtyField);
        frame.add(sellBtn);
        frame.add(result);

        frame.setSize(350, 250);
        frame.setLayout(null);
        frame.setVisible(true);
    }
}