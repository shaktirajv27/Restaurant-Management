package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Welcome extends JFrame implements ActionListener {
    JLabel title, madeBy, name1, name2, name3, guidedBy;
    JButton next,close;

    Welcome() {
        setTitle("Welcome");
        setBounds(500, 250, 600, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Font font = new Font("Arial", Font.BOLD, 20);

        title = new JLabel("Welcome To Online Restaurant Management System");
        title.setFont(font); // Set the font
        title.setBounds(50, 50, 500, 30);
        add(title);

        madeBy = new JLabel("Student Name :");
        madeBy.setBounds(70, 100, 500, 30);
        add(madeBy);

        name1 = new JLabel("Shaktiraj Vala - 992200104055");
        name1.setBounds(100, 120, 500, 30);
        add(name1);


        guidedBy = new JLabel("Guided By : Prof. Komala Gondi");
        guidedBy.setBounds(340, 130, 500, 30);
        add(guidedBy);

        next = new JButton("Next");
        next.setBounds(190, 200, 100, 30);
        next.setFocusable(false);
        add(next);
        
        close = new JButton("Close");
        close.setBounds(310, 200, 100, 30);
        close.setFocusable(false);
        add(close);
      
        close.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                dispose();
            }
        });

        next.addActionListener(this); // Registering the ActionListener

        setLayout(null);
        setVisible(true);
    }

    // Implementation of the actionPerformed method from the ActionListener interface
    public void actionPerformed(ActionEvent e) {
        select s = new select();
        s.setVisible(true);
        dispose();
    }

    public static void main(String[] args) {
        new Welcome();
    }
}
