package com.mycompany.siak2026.Model;

import com.mycompany.siak2026.Config.KoneksiDatabase;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DosenDAO {
    
    private String firstAvailable(ResultSet rs, String... candidates) throws SQLException {
        ResultSetMetaData md = rs.getMetaData();
        int cols = md.getColumnCount();
        // build set of column names in lower-case for quick lookup
        java.util.Set<String> colNames = new java.util.HashSet<>();
        for (int i = 1; i <= cols; i++) {
            colNames.add(md.getColumnLabel(i).toLowerCase());
        }
        for (String c : candidates) {
            if (c != null && colNames.contains(c.toLowerCase())) return c;
        }
        return null;
    }
    
    public List<Dosen> selectAll() {
        List<Dosen> list = new ArrayList<>();
        String sql = "SELECT * FROM dosen";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Dosen d = new Dosen();

                // cari nama kolom yang tersedia
                String colNidn = firstAvailable(rs, "nidn", "nip", "nidn_dosen", "nidn_dos");
                String colNama = firstAvailable(rs, "nama_dosen", "nama", "namaDos");
                String colAlamat = firstAvailable(rs, "alamat", "alamat_dosen");

                if (colNidn != null) d.setNip(rs.getString(colNidn));
                if (colNama != null) d.setNamaDosen(rs.getString(colNama));
                if (colAlamat != null) d.setAlamat(rs.getString(colAlamat));

                // id
                String colId = firstAvailable(rs, "id_dosen", "id");
                if (colId != null) d.setId(rs.getInt(colId));

                list.add(d);
            }

        } catch (SQLException e) {
            System.out.println("Error selectAll Dosen: " + e.getMessage());
        }
        return list;
    }

    public int update(Dosen dsn) {
        String sql = "UPDATE dosen SET nama_dosen=? WHERE nip=?";
        try (Connection conn = KoneksiDatabase.getConnection(); PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, dsn.getNamaDosen());
            pst.setString(2, dsn.getNip());
            return pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return -1;
        }
    }

    public int delete(String nip) {
        String sql = "DELETE FROM dosen WHERE nip=?";
        try (Connection conn = KoneksiDatabase.getConnection(); PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, nip);
            return pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return -1;
        }
    }
}
