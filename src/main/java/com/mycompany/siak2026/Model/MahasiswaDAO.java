package com.mycompany.siak2026.Model;

import com.mycompany.siak2026.Config.KoneksiDatabase;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class MahasiswaDAO {
    
    public int insert(Mahasiswa mhs) {
    String sql = "INSERT INTO mahasiswa (NIM, nama_mahasiswa, Jenis_kelamin, alamat) VALUES (?, ?, ?, ?)";
    try (Connection conn = KoneksiDatabase.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

        pst.setString(1, mhs.getNim());
        pst.setString(2, mhs.getNama());
        pst.setString(3, mhs.getJenisKelamin());
        pst.setString(4, mhs.getAlamat());

        int affectedRows = pst.executeUpdate();

        if (affectedRows > 0) {
            try (ResultSet generatedKeys = pst.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    mhs.setId(generatedKeys.getInt(1));
                }
            }
        }

        return affectedRows;
    } catch (SQLException e) {
        System.out.println("Error insert Mahasiswa: " + e.getMessage());
        return 0;
    }
    }

    public List<Mahasiswa> selectAll() {
        List<Mahasiswa> list = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Mahasiswa mhs = new Mahasiswa();
                mhs.setId(rs.getInt("id_mahasiswa"));
                mhs.setNim(rs.getString("NIM"));
                mhs.setNama(rs.getString("nama_mahasiswa"));
                mhs.setJenisKelamin(rs.getString("jenis_kelamin"));
                mhs.setAlamat(rs.getString("alamat"));
                list.add(mhs);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }

    public void deleteById(int id) {
        String sql = "DELETE FROM mahasiswa WHERE id_mahasiswa = ?";
        try (Connection conn = KoneksiDatabase.getConnection(); PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Data berhasil dihapus!");
            } else {
                System.out.println("Data tidak ditemukan!");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void updateById(int id, Mahasiswa mhs) {
        String sql = "UPDATE mahasiswa SET NIM = ?, Nama_mahasiswa = ?, "
                + "Jenis_kelamin = ?, alamat = ? WHERE id_mahasiswa = ?";
        try (Connection conn = KoneksiDatabase.getConnection(); PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, mhs.getNim());
            pst.setString(2, mhs.getNama());
            pst.setString(3, mhs.getJenisKelamin());
            pst.setString(4, mhs.getAlamat());
            pst.setInt(5, id);
            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Data berhasil diupdate!");
            } else {
                System.out.println("Data tidak ditemukan!");
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
