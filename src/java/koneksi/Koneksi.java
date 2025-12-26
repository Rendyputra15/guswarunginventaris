/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    public static Connection getKoneksi() {
        Connection kon = null;
        try {
            // Pastikan driver MySQL sudah di-add di Libraries
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Sesuaikan nama database Anda (guswarung)
            kon = DriverManager.getConnection("jdbc:mysql://localhost:3306/guswarung", "root", "root"); 
        } catch (Exception e) {
            System.out.println("Koneksi Gagal: " + e.getMessage());
        }
        return kon;
    }
}
