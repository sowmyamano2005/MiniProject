/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.miniproject2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class Miniproject2 extends JFrame implements ActionListener {

    JLabel titleLabel, totalLabel;
    JPanel menuPanel, cartPanel, bottomPanel;
    JButton placeOrderBtn, clearBtn;
    double totalAmount = 0.0;

    Map<String, Double> foodMenu = new LinkedHashMap<>();
    Map<String, Integer> cart = new LinkedHashMap<>();

    public Miniproject2() {
        // Frame setup
        setTitle("🍴 SOWMYA Food Ordering System");
        setSize(750, 550);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center the window
        getContentPane().setBackground(new Color(250, 250, 250));

        // Header
        titleLabel = new JLabel("Welcome to Online Food Ordering System", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(new Color(255, 87, 34));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(titleLabel, BorderLayout.NORTH);

        // Initialize food menu
        foodMenu.put("🍔 Burger", 120.0);
        foodMenu.put("🍕 Pizza", 250.0);
        foodMenu.put("🍝 Pasta", 180.0);
        foodMenu.put("🥪 Sandwich", 90.0);
        foodMenu.put("☕ Cold Coffee", 80.0);
        foodMenu.put("🧁 Cupcake", 70.0);
        foodMenu.put("🍟 Fries", 100.0);
        foodMenu.put("🥤 Milkshake", 120.0);

        // Menu Panel styling
        menuPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        menuPanel.setBackground(new Color(255, 248, 240));
        menuPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(255, 87, 34), 2), "🍽 Menu", 0, 0, new Font("Segoe UI", Font.BOLD, 16), new Color(255, 87, 34)));

        for (Map.Entry<String, Double> item : foodMenu.entrySet()) {
            JButton btn = new JButton(item.getKey() + " - ₹" + item.getValue());
            btn.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            btn.setBackground(new Color(255, 204, 188));
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createLineBorder(new Color(255, 87, 34), 2));
            btn.addActionListener(this);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            menuPanel.add(btn);
        }

        // Cart Panel
        cartPanel = new JPanel();
        cartPanel.setLayout(new BoxLayout(cartPanel, BoxLayout.Y_AXIS));
        cartPanel.setBackground(Color.WHITE);
        cartPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(76, 175, 80), 2), "🛒 Your Cart", 0, 0, new Font("Segoe UI", Font.BOLD, 16), new Color(76, 175, 80)));

        JScrollPane scroll = new JScrollPane(cartPanel);
        scroll.setPreferredSize(new Dimension(250, 350));
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(menuPanel, BorderLayout.CENTER);
        add(scroll, BorderLayout.EAST);

        // Bottom Panel
        bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        bottomPanel.setBackground(new Color(250, 250, 250));
        totalLabel = new JLabel("Total: ₹0.00");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        totalLabel.setForeground(new Color(33, 150, 243));

        placeOrderBtn = new JButton("Place Order ✅");
        clearBtn = new JButton("Clear Cart 🗑");

        styleButton(placeOrderBtn, new Color(76, 175, 80));
        styleButton(clearBtn, new Color(244, 67, 54));

        placeOrderBtn.addActionListener(e -> placeOrder());
        clearBtn.addActionListener(e -> clearCart());

        bottomPanel.add(totalLabel);
        bottomPanel.add(placeOrderBtn);
        bottomPanel.add(clearBtn);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    // Style helper for buttons
    private void styleButton(JButton btn, Color color) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
    }

    // When food button clicked
    @Override
    public void actionPerformed(ActionEvent e) {
        String buttonText = e.getActionCommand();
        String itemName = buttonText.split(" - ")[0];
        double price = foodMenu.get(itemName);

        cart.put(itemName, cart.getOrDefault(itemName, 0) + 1);
        totalAmount += price;

        updateCartDisplay();
    }

    // Update cart display
    private void updateCartDisplay() {
        cartPanel.removeAll();
        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            JLabel itemLabel = new JLabel(entry.getKey() + " x" + entry.getValue());
            itemLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            cartPanel.add(itemLabel);
        }
        totalLabel.setText(String.format("Total: ₹%.2f", totalAmount));
        cartPanel.revalidate();
        cartPanel.repaint();
    }

    // Clear the cart
    private void clearCart() {
        cart.clear();
        totalAmount = 0.0;
        updateCartDisplay();
    }

    // Place the order
    private void placeOrder() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String name = JOptionPane.showInputDialog(this, "Enter your name:");
        if (name == null || name.trim().isEmpty()) return;

        StringBuilder orderSummary = new StringBuilder("Order Summary for " + name + ":\n\n");
        for (Map.Entry<String, Integer> entry : cart.entrySet()) {
            orderSummary.append(entry.getKey()).append(" x").append(entry.getValue()).append("\n");
        }
        orderSummary.append("\nTotal Amount: ₹").append(String.format("%.2f", totalAmount));

        JOptionPane.showMessageDialog(this, orderSummary.toString(), "✅ Order Placed Successfully", JOptionPane.INFORMATION_MESSAGE);

        clearCart();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Miniproject2().setVisible(true));
    }
}
