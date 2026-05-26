package com.mycompany.siak2026.Model;

import com.mycompany.siak2026.Config.KoneksiDatabase;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MataKuliahDAO {

    public int insert(MataKuliah mk) {
        String sql = "INSERT INTO matakuliah (kode_matkul, nama_matkul, sks, semester) VALUES (?, ?, ?, ?)";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, mk.getKodeMatkul());
            pst.setString(2, mk.getNamaMatkul());
            pst.setInt(3, mk.getSks());
            pst.setInt(4, mk.getSemester());

            return pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error insert MataKuliah: " + e.getMessage());
            return 0;
        }
    }

    public List<MataKuliah> selectAll() {
        List<MataKuliah> list = new ArrayList<>();
        String sql = "SELECT kode_matkul, nama_matkul, sks, semester FROM matakuliah";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                MataKuliah mk = new MataKuliah();
                mk.setKodeMatkul(rs.getString("kode_matkul"));
                mk.setNamaMatkul(rs.getString("nama_matkul"));
                mk.setSks(rs.getInt("sks"));
                mk.setSemester(rs.getInt("semester"));
                list.add(mk);
            }
        } catch (SQLException e) {
            System.out.println("Error selectAll MataKuliah: " + e.getMessage());
        }
        return list;
    }

    public MataKuliah selectByKode(String kode) {
        String sql = "SELECT kode_matkul, nama_matkul, sks, semester FROM matakuliah WHERE kode_matkul = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, kode);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    MataKuliah mk = new MataKuliah();
                    mk.setKodeMatkul(rs.getString("kode_matkul"));
                    mk.setNamaMatkul(rs.getString("nama_matkul"));
                    mk.setSks(rs.getInt("sks"));
                    mk.setSemester(rs.getInt("semester"));
                    return mk;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error selectByKode MataKuliah: " + e.getMessage());
        }
        return null;
    }

    public int updateByKode(String kode, MataKuliah mk) {
        String sql = "UPDATE matakuliah SET nama_matkul = ?, sks = ?, semester = ? WHERE kode_matkul = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, mk.getNamaMatkul());
            pst.setInt(2, mk.getSks());
            pst.setInt(3, mk.getSemester());
            pst.setString(4, kode);

            return pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error update MataKuliah: " + e.getMessage());
            return 0;
        }
    }

    public int deleteByKode(String kode) {
        String sql = "DELETE FROM matakuliah WHERE kode_matkul = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, kode);
            return pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error delete MataKuliah: " + e.getMessage());
            return 0;
        }
    }
}
