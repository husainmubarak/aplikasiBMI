package com.mycompany.aplikasiuas;

import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class BMILogic {

    public double hitungBMI(double berat, double tinggiCm) {
        double tinggiM = tinggiCm / 100.0;
        return berat / (tinggiM * tinggiM);
    }

    public String kategoriBMI(double bmi) {
        if (bmi < 18.5) return "Kurus";
        else if (bmi < 25) return "Normal";
        else if (bmi < 30) return "Berlebih";
        else return "Obesitas";
    }

    public void simpanData(String nama, double berat, double tinggi, double bmi, String kategori) {
        String sql = "INSERT INTO bmi_data(nama, berat, tinggi, bmi, kategori) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nama);
            ps.setDouble(2, berat);
            ps.setDouble(3, tinggi);
            ps.setDouble(4, bmi);
            ps.setString(5, kategori);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Gagal simpan data: " + e.getMessage());
        }
    }

    public DefaultTableModel cariData(String keyword) {
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Nama", "Berat", "Tinggi", "BMI", "Kategori"}, 0);

        String sql = "SELECT * FROM bmi_data WHERE nama LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("nama"),
                        rs.getDouble("berat"),
                        rs.getDouble("tinggi"),
                        rs.getDouble("bmi"),
                        rs.getString("kategori")
                });
            }

        } catch (SQLException e) {
            System.out.println("Error search: " + e.getMessage());
        }
        return model;
    }
}
