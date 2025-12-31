package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminPanel extends JFrame {
    private JButton addButton;
    private JButton removeButton;
    private JButton updateButton;
    private JButton closeButton,backButton,items;

    public AdminPanel() {
        setTitle("Admin Panel");
        setBounds(500, 150,500,250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        addButton = new JButton("Add Item");
        removeButton = new JButton("Remove Item");
        updateButton = new JButton("Update Item");
        closeButton = new JButton("Close");
        backButton = new JButton("Back");
        items = new JButton("Show Items");
        
        
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                    select u = new select();
                    u.setVisible(true);
                    dispose();
            }
        });
        
        
        
         items.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                    ShowItems u = new ShowItems();
                    u.setVisible(true);
                    dispose();
            }
        });

        addButton.setBounds(10, 50, 100, 30);
        addButton.setFocusable(false);
        removeButton.setBounds(120, 50, 120, 30);
        removeButton.setFocusable(false);
        updateButton.setBounds(250, 50, 120, 30);
        updateButton.setFocusable(false);
        closeButton.setBounds(380, 180, 100, 30);
        closeButton.setFocusable(false);
        backButton.setBounds(185, 100, 100, 30);
        backButton.setFocusable(false);
        items.setBounds(380, 50, 100, 30);
        items.setFocusable(false);
        
        


        addButton.addActionListener(e -> new AddItemDialog(this).setVisible(true));

        removeButton.addActionListener(e -> {
            String itemId = JOptionPane.showInputDialog("Enter Item ID to remove:");
            if (itemId != null && !itemId.isEmpty()) {
                int id = Integer.parseInt(itemId);
                try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/restaurant", "root", "")) {
                    Database database = new Database(connection);
                    database.removeItem(id);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                }
            }
        });

        updateButton.addActionListener(e -> new UpdateItemDialog(this).setVisible(true));

        closeButton.addActionListener(e -> dispose());

        JLabel label = new JLabel("Admin Panel");
        label.setBounds(200, 10, 100, 30);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(label);
        panel.add(addButton);
        panel.add(removeButton);
        panel.add(updateButton);
        panel.add(closeButton);
        panel.add(backButton);
        panel.add(items);

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AdminPanel().setVisible(true);
        });
    }
}

class AddItemDialog extends JFrame {
    private JTextField idField;
    private JTextField nameField;
    private JTextField priceField;
    private AdminPanel parent;

    public AddItemDialog(AdminPanel parent) {
        setTitle("Add Item");
        setSize(300, 200);
        setLocationRelativeTo(null);

        this.parent = parent;

        idField = new JTextField(10);
        nameField = new JTextField(10);
        priceField = new JTextField(10);

        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText(); // Get name from nameField
                double price = Double.parseDouble(priceField.getText());

                Item item = new Item(id, name, price); // Create Item object with name
                try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/restaurant", "root", "")) {
                    Database database = new Database(connection);
                    database.addItem(item);
                }
                JOptionPane.showMessageDialog(null, "Item added successfully.");
                parent.setVisible(true); // Show AdminPanel after adding item
                dispose();
            } catch (NumberFormatException | SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("ID:")).setBounds(10, 10, 50, 20);
        panel.add(idField).setBounds(100, 10, 150, 20);
        panel.add(new JLabel("Name:")).setBounds(10, 40, 50, 20);
        panel.add(nameField).setBounds(100, 40, 150, 20);
        panel.add(new JLabel("Price:")).setBounds(10, 70, 50, 20);
        panel.add(priceField).setBounds(100, 70, 150, 20);
        panel.add(addButton).setBounds(100, 130, 70, 20);

        add(panel);
    }
}

class UpdateItemDialog extends JFrame {
    private JTextField idField;
    private JTextField nameField;
    private JTextField priceField;
    private AdminPanel parent;

    public UpdateItemDialog(AdminPanel parent) {
        setTitle("Update Item");
        setSize(300, 200);
        setLocationRelativeTo(null);

        this.parent = parent;

        idField = new JTextField(10);
        nameField = new JTextField(10);
        priceField = new JTextField(10);

        JButton updateButton = new JButton("Update");
        updateButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                double price = Double.parseDouble(priceField.getText());

                Item item = new Item(id, name, price);
                try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/restaurant", "root", "")) {
                    Database database = new Database(connection);
                    database.updateItem(item);
                }
                JOptionPane.showMessageDialog(null, "Item updated successfully.");
                parent.setVisible(true); // Show AdminPanel after updating item
                dispose();
            } catch (NumberFormatException | SQLException ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("ID:")).setBounds(10, 10, 50, 20);
        panel.add(idField).setBounds(100, 10, 150, 20);
        panel.add(new JLabel("Name:")).setBounds(10, 40, 50, 20);
        panel.add(nameField).setBounds(100, 40, 150, 20);
        panel.add(new JLabel("Price:")).setBounds(10, 70, 50, 20);
        panel.add(priceField).setBounds(100, 70, 150, 20);
        panel.add(updateButton).setBounds(100, 130, 90, 20);

        add(panel);
    }
}

class Database {
    private Connection connection;

    public Database(Connection connection) {
        this.connection = connection;
    }

    public void addItem(Item item) throws SQLException {
        try (PreparedStatement preparedStatement = connection.prepareStatement("INSERT INTO items (id, name, price) VALUES (?, ?, ?)")) {
            preparedStatement.setInt(1, item.getId());
            preparedStatement.setString(2, item.getName());
            preparedStatement.setDouble(3, item.getPrice());

            preparedStatement.executeUpdate();
        }
    }

    public void removeItem(int itemId) throws SQLException {
        try (PreparedStatement preparedStatement = connection.prepareStatement("DELETE FROM items WHERE id = ?")) {
            preparedStatement.setInt(1, itemId);

            preparedStatement.executeUpdate();
        }
    }

    public void updateItem(Item item) throws SQLException {
        try (PreparedStatement preparedStatement = connection.prepareStatement("UPDATE items SET name = ?, price = ? WHERE id = ?")) {
            preparedStatement.setString(1, item.getName());
            preparedStatement.setDouble(2, item.getPrice());
            preparedStatement.setInt(3, item.getId());

            preparedStatement.executeUpdate();
        }
    }
}

class Item {
    private int id;
    private String name;
    private double price;

    public Item(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
