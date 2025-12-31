
package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class admin extends JFrame implements ActionListener {


    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginButton,closeButton,backButton;


    private Object frame;



    admin() {
        setTitle("Login");
        setBounds(500,250,500,300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        usernameField = new JTextField();
        usernameField.setBounds(200,50,200,25);
        add(usernameField);
        JLabel header = new JLabel("Username :");
        header.setBounds(50,50, 500, 30);
        header.setFocusable(false);

        add(header);


        passwordField = new JPasswordField();
        passwordField.setBounds(200,100,200,25);
        add(passwordField);
        JLabel header2 = new JLabel("Password:");
        header2.setBounds(50,100, 500, 30);
        header2.setFocusable(false);
        add(header2);



        loginButton = new JButton("Login");
        loginButton.setBounds(200,150,75,25);
        loginButton.setFocusable(false);
        add(loginButton);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String uname = usernameField.getText();
                char[] psw = passwordField.getPassword();
                String password = new String(psw);

                if(uname.equals("user") && password.equals("pass")) {
                    JOptionPane.showMessageDialog((Component) frame, "You are successfully logged in");

                    AdminPanel s = new AdminPanel();
                    s.setVisible(true);
                    dispose();

                } else {
                    JOptionPane.showMessageDialog((Component) frame, "Invalid username and password");
                }
            }
        });


        closeButton = new JButton("Close");
        closeButton.setBounds(325,150,75,25);
        closeButton.setFocusable(false);
        add(closeButton);

        closeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                dispose();
            }
        });




        backButton = new JButton("Back");
        backButton.setBounds(263,200,70,25);
        backButton.setFocusable(false);
        add(backButton);
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                select s = new select();
                s.setVisible(true);
                dispose();
            }
        });




        setLayout(null);
        setVisible(true);
    }


    public void actionPerformed(ActionEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
