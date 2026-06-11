package com.mycompany.taskmain;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashSet;
import javax.swing.*;

public class TaskPractice extends JFrame implements ActionListener {

    private JButton btnAdd, btnRemove, btnMarkBought, btnView;
    private DefaultListModel<String> listModel;
    private JList<String> listGroceries;
    private JScrollPane scrollPane;
    private HashSet<String> groceryItems;
    private JTextField txtEnterItem;
    private JLabel lblEnterItem;

    public TaskPractice(){
        groceryItems = new HashSet<>();
        listModel = new DefaultListModel<>();

        setTitle("Grocery List - Set A");
        setSize(360, 380); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // --- Top Row: Input Field Left, Label Right ---
        txtEnterItem = new JTextField();
        txtEnterItem.setBounds(20, 30, 140, 30);
        add(txtEnterItem);

        lblEnterItem = new JLabel("Enter Grocery Item");
        lblEnterItem.setBounds(170, 30, 150, 30);
        add(lblEnterItem);

        // --- Left Side: Button Stack ---
        btnAdd = new JButton("Add Item");
        btnAdd.setBounds(20, 80, 140, 30);
        add(btnAdd);

        btnRemove = new JButton("Remove Item");
        btnRemove.setBounds(20, 120, 140, 30);
        add(btnRemove);

        btnMarkBought = new JButton("Mark as Bought");
        btnMarkBought.setBounds(20, 160, 140, 30);
        add(btnMarkBought);

        btnView = new JButton("View List");
        btnView.setBounds(20, 200, 140, 30);
        add(btnView);

        // --- Right Side: Grocery Display JList ---
        listGroceries = new JList<>(listModel);
        scrollPane = new JScrollPane(listGroceries);
        scrollPane.setBounds(180, 80, 145, 220); 
        add(scrollPane);

        // Event Registration
        btnAdd.addActionListener(this);
        btnRemove.addActionListener(this);
        btnMarkBought.addActionListener(this);
        btnView.addActionListener(this);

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
            if (indexSelected != -1) {
                String selected = listModel.getElementAt(indexSelected);
                groceryItems.remove(selected);
                listModel.remove(indexSelected);
            } else {
                JOptionPane.showMessageDialog(this, "Select an item to remove", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        if (e.getSource() == btnMarkBought) {
            int indexSelected = listGroceries.getSelectedIndex();
            if (indexSelected != -1) {
                String boughtItem = listModel.getElementAt(indexSelected);
                listModel.set(indexSelected, boughtItem + "(Bought)");
                listGroceries.setSelectedIndex(-1);
            } else {
                JOptionPane.showMessageDialog(this, "Select an item to mark as bought", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }   
        }

         if (e.getSource() == btnView) {
            String summary = "Grocery: \n";
            for(String item : groceryItems){
                summary += item + "\n";
            }
            JOptionPane.showMessageDialog(this, summary, "View List", JOptionPane.INFORMATION_MESSAGE);
        }
         
    }
}