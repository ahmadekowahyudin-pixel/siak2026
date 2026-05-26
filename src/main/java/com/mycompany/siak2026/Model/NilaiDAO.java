package com.mycompany.siak2026.Model;

import com.mycompany.siak2026.Config.KoneksiDatabase;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NilaiDAO {

    public int insert(Nilai n) {
        String sql = "INSERT INTO nilai (id_nilai, id_mahasiswa, kode_mata_kuliah, nilai_angka, nilai_huruf, semester) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, n.getIdNilai());
            pst.setString(2, n.getIdMahasiswa());
            pst.setString(3, n.getKodeMataKuliah());
            pst.setDouble(4, n.getNilaiAngka());
            pst.setString(5, n.getNilaiHuruf());
            pst.setInt(6, n.getSemester());

            return pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error insert Nilai: " + e.getMessage());
            return 0;
        }
    }

    public List<Nilai> selectAll() {
        List<Nilai> list = new ArrayList<>();
        String sql = "SELECT id_nilai, id_mahasiswa, kode_mata_kuliah, nilai_angka, nilai_huruf, semester FROM nilai";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                Nilai n = new Nilai();
                n.setIdNilai(rs.getString("id_nilai"));
                n.setIdMahasiswa(rs.getString("id_mahasiswa"));
                n.setKodeMataKuliah(rs.getString("kode_mata_kuliah"));
                n.setNilaiAngka(rs.getDouble("nilai_angka"));
                n.setNilaiHuruf(rs.getString("nilai_huruf"));
                n.setSemester(rs.getInt("semester"));
                list.add(n);
            }
        } catch (SQLException e) {
            System.out.println("Error selectAll Nilai: " + e.getMessage());
        }
        return list;
    }

    public Nilai selectById(String idNilai) {
        String sql = "SELECT id_nilai, id_mahasiswa, kode_mat_kuliah, nilai_angka, nilai_huruf, semester FROM nilai WHERE id_nilai = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, idNilai);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    Nilai n = new Nilai();
                    n.setIdNilai(rs.getString("id_nilai"));
                    n.setIdMahasiswa(rs.getString("id_mahasiswa"));
                    n.setKodeMataKuliah(rs.getString("kode_mata_kuliah"));
                    n.setNilaiAngka(rs.getDouble("nilai_angka"));
                    n.setNilaiHuruf(rs.getString("nilai_huruf"));
                    n.setSemester(rs.getInt("semester"));
                    return n;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error selectById Nilai: " + e.getMessage());
        }
        return null;
    }

    public int updateById(String idNilai, Nilai n) {
        String sql = "UPDATE nilai SET id_mahasiswa = ?, kode_mata_kuliah = ?, nilai_angka = ?, nilai_huruf = ?, semester = ? WHERE id_nilai = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, n.getIdMahasiswa());
            pst.setString(2, n.getKodeMataKuliah());
            pst.setDouble(3, n.getNilaiAngka());
            pst.setString(4, n.getNilaiHuruf());
            pst.setInt(5, n.getSemester());
            pst.setString(6, idNilai);

            return pst.executeUpdate();     
        } catch (SQLException e) {
            System.out.println("Error update Nilai: " + e.getMessage());
            return 0;
        }
    }

    public int deleteById(String idNilai) {
        String sql = "DELETE FROM nilai WHERE id_nilai = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, idNilai);
            return pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error delete Nilai: " + e.getMessage());
            return 0;
        }
    }
}
