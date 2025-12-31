package main;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.awt.image.BufferedImage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;

public class UserMenu extends JFrame {

    private Connection conn;
    private JPanel menuPanel;

    public UserMenu() {

        // UI Look & Feel
        UIManager.put("Label.font", new Font("Segoe UI", Font.PLAIN, 13));
        UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 12));
        UIManager.put("TextField.font", new Font("Segoe UI", Font.PLAIN, 12));

        // Database connection
        try {
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/restaurant",
                    "root",
                    ""
            );
            createTables();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Connection Failed");
            return;
        }

        setTitle("Restaurant Management System");
        setSize(650, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(null);

        menuPanel = new JPanel(null);
        menuPanel.setBorder(BorderFactory.createTitledBorder("Menu"));
        loadMenuItems();

        JScrollPane scroll = new JScrollPane(menuPanel);
        scroll.setBounds(10, 10, 420, 330);

        JPanel orderPanel = new JPanel(null);
        orderPanel.setBounds(440, 10, 180, 330);
        orderPanel.setBorder(BorderFactory.createTitledBorder("Order"));

        JButton placeOrder = new JButton("Pay & Generate QR");
        placeOrder.setBounds(15, 40, 150, 35);
        placeOrder.setBackground(new Color(46, 204, 113));
        placeOrder.setForeground(Color.WHITE);
        placeOrder.addActionListener(e -> showTotal());

        JButton clear = new JButton("Clear");
        clear.setBounds(15, 95, 150, 35);
        clear.setBackground(new Color(231, 76, 60));
        clear.setForeground(Color.WHITE);
        clear.addActionListener(e -> clearOrder());

        JButton close = new JButton("Close");
        close.setBounds(15, 150, 150, 35);
        close.addActionListener(e -> dispose());

        orderPanel.add(placeOrder);
        orderPanel.add(clear);
        orderPanel.add(close);

        mainPanel.add(scroll);
        mainPanel.add(orderPanel);

        add(mainPanel);
        setVisible(true);
    }

    // ================= DATABASE =================

    private void createTables() throws SQLException {
        Statement st = conn.createStatement();

        st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS items (" +
                        "id INT AUTO_INCREMENT PRIMARY KEY," +
                        "name VARCHAR(100)," +
                        "price DOUBLE)"
        );

        st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS orders (" +
                        "id INT AUTO_INCREMENT PRIMARY KEY," +
                        "order_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                        "total_amount DOUBLE," +
                        "payment_status VARCHAR(20))"
        );
    }

    private void saveOrder(double total, String status) {
        try {
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO orders (total_amount, payment_status) VALUES (?, ?)"
            );
            ps.setDouble(1, total);
            ps.setString(2, status);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= MENU =================

    private void loadMenuItems() {
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM items");

            int y = 20;
            while (rs.next()) {
                JPanel item = new JPanel(null);
                item.setBounds(0, y, 400, 35);

                JCheckBox cb = new JCheckBox(
                        rs.getString("name") + " - ₹" + rs.getDouble("price")
                );
                cb.setBounds(10, 5, 220, 20);

                JTextField qty = new JTextField("1");
                qty.setBounds(300, 5, 40, 20);

                JLabel ql = new JLabel("Qty:");
                ql.setBounds(260, 5, 40, 20);

                item.add(cb);
                item.add(ql);
                item.add(qty);

                menuPanel.add(item);
                y += 40;
            }

            menuPanel.setPreferredSize(new Dimension(400, y + 20));

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ================= PAYMENT =================

    private void showTotal() {

        double total = 0;
        StringBuilder receipt = new StringBuilder();
        boolean selected = false;

        for (Component c : menuPanel.getComponents()) {
            if (c instanceof JPanel) {
                JPanel p = (JPanel) c;

                JCheckBox cb = null;
                JTextField qty = null;

                for (Component ic : p.getComponents()) {
                    if (ic instanceof JCheckBox) cb = (JCheckBox) ic;
                    if (ic instanceof JTextField) qty = (JTextField) ic;
                }

                if (cb != null && cb.isSelected()) {
                    selected = true;
                    double price = Double.parseDouble(
                            cb.getText().substring(cb.getText().lastIndexOf("₹") + 1)
                    );
                    int q = Integer.parseInt(qty.getText());
                    total += price * q;

                    receipt.append(cb.getText())
                           .append(" x ").append(q).append("\n");
                }
            }
        }

        if (!selected) {
            JOptionPane.showMessageDialog(this, "No items selected!");
            return;
        }

        receipt.append("\nTOTAL: ₹").append(String.format("%.2f", total));

        ImageIcon qr = generateQRCode("PAYMENT AMOUNT: " + total);

        JLabel text = new JLabel("<html><b>Total Amount: ₹" + total + "</b></html>");
        JLabel qrLabel = new JLabel(qr);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(text, BorderLayout.NORTH);
        panel.add(qrLabel, BorderLayout.CENTER);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                panel,
                "Scan QR & Complete Payment",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {

            saveOrder(total, "PAID");

            JOptionPane.showMessageDialog(this, "✅ Payment Successful");

            showReceipt(
                    "========= RECEIPT =========\n" +
                    receipt +
                    "\n\nPayment Status: PAID\n" +
                    "Payment Mode: QR Code\n" +
                    "==========================="
            );

            clearOrder();
        }
    }

    // ================= RECEIPT =================

    private void showReceipt(String text) {
        JFrame f = new JFrame("Receipt");
        f.setSize(350, 450);
        f.setLocationRelativeTo(null);

        JTextArea area = new JTextArea(text);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));
        area.setEditable(false);

        JButton print = new JButton("🖨 Print");
        print.addActionListener(e -> printReceipt(area));

        f.add(new JScrollPane(area), BorderLayout.CENTER);
        f.add(print, BorderLayout.SOUTH);
        f.setVisible(true);
    }

    private void printReceipt(JTextArea area) {
        try {
            if (area.print()) {
                JOptionPane.showMessageDialog(this, "Printed Successfully");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= QR =================

    private ImageIcon generateQRCode(String text) {
        try {
            QRCodeWriter writer = new QRCodeWriter();
            BitMatrix matrix = writer.encode(text, BarcodeFormat.QR_CODE, 200, 200);

            BufferedImage img = new BufferedImage(200, 200, BufferedImage.TYPE_INT_RGB);
            for (int x = 0; x < 200; x++) {
                for (int y = 0; y < 200; y++) {
                    img.setRGB(x, y, matrix.get(x, y) ? 0x000000 : 0xFFFFFF);
                }
            }
            return new ImageIcon(img);
        } catch (WriterException e) {
            return null;
        }
    }

    // ================= CLEAR =================

    private void clearOrder() {
        for (Component c : menuPanel.getComponents()) {
            if (c instanceof JPanel) {
                for (Component ic : ((JPanel) c).getComponents()) {
                    if (ic instanceof JCheckBox) ((JCheckBox) ic).setSelected(false);
                    if (ic instanceof JTextField) ((JTextField) ic).setText("1");
                }
            }
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {
        SwingUtilities.invokeLater(UserMenu::new);
    }
}
