/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.taskmain;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashSet;
import javax.swing.*;

public class ClearPractice extends JFrame implements ActionListener {

    private JButton btnAdd, btnRemove, btnView, btnClear;
    private DefaultListModel<String> listModel;
    private JList<String> listGroceries;
    private JScrollPane scrollPane;
    private HashSet<String> groceryItems;
    private JTextField txtEnterItem;
    private JLabel lblEnterItem;

    public ClearPractice(){
        groceryItems = new HashSet<>();
        listModel = new DefaultListModel<>();

        setTitle("Grocery List - Set B");
        setSize(360, 380); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // --- Top Row: Label Left, Input Field Right ---
        lblEnterItem = new JLabel("Enter Grocery Item");
        lblEnterItem.setBounds(20, 30, 120, 30);
        add(lblEnterItem);

        txtEnterItem = new JTextField();
        txtEnterItem.setBounds(150, 30, 175, 30);
        add(txtEnterItem);

        // --- Left Side: Grocery Display JList ---
        listGroceries = new JList<>(listModel);
        scrollPane = new JScrollPane(listGroceries);
        scrollPane.setBounds(20, 80, 145, 220);
        add(scrollPane);

        // --- Right Side: Button Stack ---
        btnAdd = new JButton("Add Item");
        btnAdd.setBounds(185, 80, 140, 30);
        add(btnAdd);

        btnRemove = new JButton("Remove Item");
        btnRemove.setBounds(185, 120, 140, 30);
        add(btnRemove);

        btnClear = new JButton("Clear Item");
        btnClear.setBounds(185, 160, 140, 30);
        add(btnClear);

        btnView = new JButton("View List");
        btnView.setBounds(185, 200, 140, 30);
        add(btnView);

        // Event Registration
        btnAdd.addActionListener(this);
        btnRemove.addActionListener(this);
        btnView.addActionListener(this);
        btnClear.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == btnAdd){
            String item = txtEnterItem.getText().trim();
            if(item.isEmpty()){
                JOptionPane.showMessageDialog(this, "Item cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if(groceryItems.add(item)){
                listModel.addElement(item);
                txtEnterItem.setText("");
            }else{
                JOptionPane.showMessageDialog(this, "Item already exists", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        if (e.getSource() == btnRemove) {
            int indexSelected = listGroceries.getSelectedIndex();
            if (indexSelected == -1) {
                JOptionPane.showMessageDialog(this, "Select an item to remove", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String selected = listModel.getElementAt(indexSelected);
            groceryItems.remove(selected);
            listModel.remove(indexSelected);
        }

        if (e.getSource() == btnView) {
            
            String summary = "Grocery: \n";
            for(String item : groceryItems){
                summary += item + "\n";
            }
            JOptionPane.showMessageDialog(this, summary, "View List", JOptionPane.INFORMATION_MESSAGE);
            
       
        }

        if(e.getSource() == btnClear){
            groceryItems.clear();
            listModel.clear();
            txtEnterItem.setText("");
        }
    }
}