package com.mycompany.aplikasiuas;

import javax.swing.*;
import java.awt.*;

public class BMIGUI extends JFrame {
    private JTextField tfNama, tfBerat, tfTinggi, tfSearch;
    private JLabel lblHasil;
    private JTable table;
    private BMILogic logic = new BMILogic();

    public BMIGUI() {
        setTitle("Aplikasi BMI");
        setSize(900, 500);
        setLayout(new GridLayout(1, 2));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(panelInput());
        add(panelTabel());
        setLocationRelativeTo(null);
    }

    private JPanel panelInput() {
        JPanel p = new JPanel(new GridLayout(8, 1, 5, 5));
        p.setBorder(BorderFactory.createTitledBorder("Hitung BMI"));

        tfNama = new JTextField();
        tfBerat = new JTextField();
        tfTinggi = new JTextField();
        lblHasil = new JLabel("");

        JButton btnHitung = new JButton("Hitung & Simpan");
        JButton btnReset = new JButton("Reset");
        btnHitung.addActionListener(e -> aksiHitung());
        btnReset.addActionListener(e -> resetForm());

        p.add(new JLabel("Nama:"));
        p.add(tfNama);
        p.add(new JLabel("Berat (kg):"));
        p.add(tfBerat);
        p.add(new JLabel("Tinggi (cm):"));
        p.add(tfTinggi);
        p.add(btnHitung);
        p.add(btnReset);
        p.add(lblHasil);

        return p;
    }

    private JPanel panelTabel() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder("Riwayat BMI"));

        tfSearch = new JTextField();
        tfSearch.addCaretListener(e -> loadData());

        table = new JTable();
        loadData();

        p.add(tfSearch, BorderLayout.NORTH);
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        return p;
    }

    private void aksiHitung() {
        try {
            String nama = tfNama.getText();
            double berat = Double.parseDouble(tfBerat.getText());
            double tinggi = Double.parseDouble(tfTinggi.getText());

            double bmi = logic.hitungBMI(berat, tinggi);
            String kategori = logic.kategoriBMI(bmi);

            lblHasil.setText("BMI: " + String.format("%.2f", bmi) + " (" + kategori + ")");
            logic.simpanData(nama, berat, tinggi, bmi, kategori);

            loadData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Input tidak valid!");
        }
    }
    
    private void resetForm(){
        tfNama.setText("");
        tfBerat.setText("");
        tfTinggi.setText("");
        lblHasil.setText("");
    }

    private void loadData() {
        String key = tfSearch.getText();
        table.setModel(logic.cariData(key));
    }
}
