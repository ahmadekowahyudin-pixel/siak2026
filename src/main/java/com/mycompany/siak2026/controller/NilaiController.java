package com.mycompany.siak2026.controller;

import com.mycompany.siak2026.Model.Nilai;
import com.mycompany.siak2026.Model.NilaiDAO;
import com.mycompany.siak2026.view.FormNilai;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class NilaiController {

    private final FormNilai view;
    private final NilaiDAO dao;

    public NilaiController(FormNilai view) {
        this.view = view;
        this.dao = new NilaiDAO();
        tampilDataNilai();
    }

    public void tampilDataNilai() {
        if (view == null || view.getTblNilai() == null) {
            System.out.println("View atau tabel belum siap");
            return;
        }

        List<Nilai> list = dao.selectAll();
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) view.getTblNilai().getModel();
        model.setRowCount(0);   
        for (Nilai n : list) {
            Object[] row = {
                n.getIdNilai(),
                n.getIdMahasiswa(),
                n.getKodeMataKuliah(),
                n.getNilaiAngka(),
                n.getNilaiHuruf(),
                n.getSemester()
            };
            model.addRow(row);
        }
    }

    public void simpanNilai() {
        // Ambil nilai dari form (sesuaikan nama getter di FormNilai)
        String idNilai = view.getTFIdNilai().getText().trim();
        String idMhs = view.getTFIdMahasiswa().getText().trim();
        String kodeMK = view.getTFKodeMK().getText().trim();
        String nilaiAngkaStr = view.getTFNilaiAngka().getText().trim();
        String nilaiHuruf = view.getTFNilaiHuruf().getText().trim();
        String semesterStr = view.getTFSemester().getText().trim();

        // Validasi input kosong
        if (idNilai.isEmpty() || idMhs.isEmpty() || kodeMK.isEmpty()
                || nilaiAngkaStr.isEmpty() || nilaiHuruf.isEmpty() || semesterStr.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Semua input nilai harus terisi!");
            return;
        }

        try {
            double nilaiAngka = Double.parseDouble(nilaiAngkaStr);
            int semester = Integer.parseInt(semesterStr);

            // Cek apakah idNilai sudah ada -> update jika user setuju
            Nilai existing = dao.selectById(idNilai);
            if (existing != null) {
                int pilihan = JOptionPane.showConfirmDialog(view,
                        "ID Nilai sudah ada. Ingin mengupdate data yang ada?",
                        "Konfirmasi Update",
                        JOptionPane.YES_NO_OPTION);
                if (pilihan == JOptionPane.YES_OPTION) {
                    Nilai nUpdate = new Nilai(idNilai, idMhs, kodeMK, nilaiAngka, nilaiHuruf, semester);
                    int updated = dao.updateById(idNilai, nUpdate);
                    if (updated > 0) {
                        JOptionPane.showMessageDialog(view, "Data berhasil diupdate.");
                        tampilDataNilai();
                        kosongkanForm();
                    } else {
                        JOptionPane.showMessageDialog(view, "Gagal mengupdate data.");
                    }
                }
                return;
            }

            // Insert baru
            Nilai n = new Nilai(idNilai, idMhs, kodeMK, nilaiAngka, nilaiHuruf, semester);
            int result = dao.insert(n);
            if (result > 0) {
                JOptionPane.showMessageDialog(view, "Data Nilai berhasil disimpan!");
                tampilDataNilai();   // refresh tabel
                kosongkanForm();
            } else {
                JOptionPane.showMessageDialog(view, "Data Nilai gagal disimpan. Periksa koneksi/konstraint DB.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Nilai Angka harus angka desimal dan Semester harus angka bulat!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Terjadi kesalahan: " + ex.getMessage());
        }
    }

    public void kosongkanForm() {
        view.getTFIdNilai().setText("");
        view.getTFIdMahasiswa().setText("");
        view.getTFKodeMK().setText("");
        view.getTFNilaiAngka().setText("");
        view.getTFNilaiHuruf().setText("");
        view.getTFSemester().setText("");
        view.getTFIdNilai().setEnabled(true);
    }
}
