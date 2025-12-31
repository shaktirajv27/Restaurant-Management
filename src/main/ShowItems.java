package main;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ShowItems extends JFrame implements ActionListener {
    private JTable itemListTable;
    private JScrollPane scrollPane;
    private JButton backButton;

    public ShowItems() {
        super("Item List");

        // Initialize Swing components
        itemListTable = new JTable();
        scrollPane = new JScrollPane(itemListTable);

        // Set layout and add components
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);

        // Set frame properties
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setVisible(true);

        // Create and add back button
        backButton = new JButton("Back");
        backButton.addActionListener(this); // Register the action listener
        add(backButton, BorderLayout.SOUTH); // Add button to the bottom of the frame

        // Load data from database
        loadDataFromDatabase();
    }

    private void loadDataFromDatabase() {
        try {
            // Load the MySQL JDBC driver class
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to your database
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/restaurant", "root", "");

            // Execute query to get item list
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM items");

            // Create a table model to hold the data
            DefaultTableModel model = new DefaultTableModel();

            // Retrieve metadata for column names
            ResultSetMetaData metaData = resultSet.getMetaData();
            int columnCount = metaData.getColumnCount();
            for (int columnIndex = 1; columnIndex <= columnCount; columnIndex++) {
                model.addColumn(metaData.getColumnLabel(columnIndex));
            }

            // Populate the table model with data from the result set
            while (resultSet.next()) {
                Object[] rowData = new Object[columnCount];
                for (int i = 0; i < columnCount; i++) {
                    rowData[i] = resultSet.getObject(i + 1);
                }
                model.addRow(rowData);
            }

            // Set the table model to the JTable
            itemListTable.setModel(model);

            // Close connections
            resultSet.close();
            statement.close();
            connection.close();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent e) {
        // Handle button click event
        if (e.getSource() == backButton) {
            // Open the AdminPanel and close the current window
            AdminPanel adminPanel = new AdminPanel();
            adminPanel.setVisible(true);
            dispose(); // Close the current window
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ShowItems::new);
    }
}
