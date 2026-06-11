/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.starbukomain;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class StarBukoWelcome extends JFrame implements ActionListener {
    private final JLabel lblHeader;
    private final JLabel lblMessage;
    private final JButton btnRegister;
    
    StarBukoWelcome(){
        setSize(600,400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        lblHeader = new JLabel ("Welcome to StarBuko", SwingConstants.CENTER);
        lblHeader.setBounds(100,50,400,40);
        add(lblHeader);
        
        lblMessage = new JLabel ("Bakit malungkot ang beshy ko!!!!! Pindutin ang Register para magsimula!!!!!", SwingConstants.CENTER);
        lblMessage.setBounds(50, 120, 500,30);
        add(lblMessage);
        
        btnRegister = new JButton ("Register");
        btnRegister.setBounds(250,200,100,40);
        add(btnRegister);
        
        btnRegister.addActionListener(this);
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
            new StarBukoMenu();
            dispose();
    }
    
}
