/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class select extends JFrame implements ActionListener
{



    JButton admin, user,close;

    select() {

        setTitle("select");
        setBounds(500,250,350,350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        admin = new JButton("Admin");
        admin.setBounds(70,50,200,40);
        admin.setFocusable(false);
        admin.addActionListener(this);
        add(admin);

        user = new JButton("User");
        user.setBounds(70,130,200,40);
        user.setFocusable(false);
        add(user);
        
         user.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                    UserMenu u = new UserMenu();
                    u.setVisible(true);
                    dispose();
            }
        });

        close = new JButton("Close");
        close.setBounds(185,190,80,30);
        close.setFocusable(false);
        add(close);
        close.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                dispose();
            }
        });


        setLayout(null);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==admin){
            new admin();
        }
        setVisible(false);
    }
}

