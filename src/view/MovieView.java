/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.JFrame;

/**
 *
 * @author LENOVO
 */
public class MovieView extends JFrame {
    public JTable tabelMovie;
    public DefaultTableModel tableModel;
    public JTextField txtJudul, txtAlur, txtPenokohan, txtAkting;
    public JButton btnTambah, btnUpdate, btnDelete, btnClear;
    
    public MovieView(){
        setTitle("Sistem Pengelolaan Film");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        String[] kol = {"Judul", "Alur", "Penokohan", "Akting", "Nilai"};
        tableModel = new DefaultTableModel(kol, 0);
        tabelMovie = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabelMovie);
        scrollPane.setBounds(20, 20, 450, 350);
        add(scrollPane);
        
        // Inpput
        JLabel labelJudul = new JLabel("Judul");
        labelJudul.setBounds(500, 20, 100, 20);
        add(labelJudul);
        txtJudul = new JTextField();
        txtJudul.setBounds(500, 40, 150, 25);
        add(txtJudul);
        
        JLabel lblAlur = new JLabel("Alur");
        lblAlur.setBounds(500, 70, 100, 20);
        add(lblAlur);
        txtAlur = new JTextField();
        txtAlur.setBounds(500, 90, 150, 25);
        add(txtAlur);

        JLabel lblPenokohan = new JLabel("Penokohan");
        lblPenokohan.setBounds(500, 120, 100, 20);
        add(lblPenokohan);
        txtPenokohan = new JTextField();
        txtPenokohan.setBounds(500, 140, 150, 25);
        add(txtPenokohan);

        JLabel lblAkting = new JLabel("Akting");
        lblAkting.setBounds(500, 170, 100, 20);
        add(lblAkting);
        txtAkting = new JTextField();
        txtAkting.setBounds(500, 190, 150, 25);
        add(txtAkting);
        
        // Button
        btnTambah = new JButton("Tambah");
        btnTambah.setBounds(500, 230, 150, 25);
        add(btnTambah);
        
        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(500, 265, 150, 25);
        add(btnUpdate);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(500, 300, 150, 25);
        add(btnDelete);

        btnClear = new JButton("Clear");
        btnClear.setBounds(500, 335, 150, 25);
        add(btnClear);
    }
}
