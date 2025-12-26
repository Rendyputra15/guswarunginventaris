package controller;

import koneksi.Koneksi;
import model.Inventaris;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// URL untuk mengakses halaman ini nanti: localhost:8080/NamaProject/inventaris
@WebServlet(name = "InventarisServlet", urlPatterns = {"/inventaris"})
public class InventarisServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Siapkan wadah list
        List<Inventaris> listBarang = new ArrayList<>();
        
        try {
            // 2. Koneksi ke Database
            Connection conn = Koneksi.getKoneksi();
            Statement stmt = conn.createStatement();
            
            // 3. Jalankan Query SELECT
            String sql = "SELECT * FROM inventaris ORDER BY name ASC";
            ResultSet rs = stmt.executeQuery(sql);
            
            // 4. Masukkan hasil query ke dalam List Java
            while (rs.next()) {
                Inventaris brg = new Inventaris(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("quantity"),
                    rs.getString("unit"),
                    rs.getInt("minimal_stock"),
                    rs.getDouble("price"),
                    rs.getString("status")
                );
                listBarang.add(brg);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // 5. Kirim List Data ke Halaman JSP (View)
        request.setAttribute("dataStok", listBarang);
        
        // 6. Buka Halaman JSP
        request.getRequestDispatcher("inventaris.jsp").forward(request, response);
    }
}