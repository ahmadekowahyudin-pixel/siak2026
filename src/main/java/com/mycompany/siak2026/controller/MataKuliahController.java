package com.mycompany.siak2026.controller;

import com.mycompany.siak2026.Model.MataKuliah;
import com.mycompany.siak2026.Model.MataKuliahDAO;
import com.mycompany.siak2026.view.FormMataKuliah;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class MataKuliahController {

    private final FormMataKuliah view;
    private final MataKuliahDAO dao;

    public MataKuliahController(FormMataKuliah view) {
        this.view = view;
        this.dao = new MataKuliahDAO();
        tampilDataMataKuliah();
    }

    public void tampilDataMataKuliah() {
        if (view == null || view.getTblMataKuliah() == null) {
            System.out.println("View atau tabel belum siap");
            return;
        }
        List<MataKuliah> list = dao.selectAll();
        DefaultTableModel model = (DefaultTableModel) view.getTblMataKuliah().getModel();
        model.setRowCount(0);
        for (MataKuliah mk : list) {
            Object[] row = {
                mk.getKodeMatkul(),
                mk.getNamaMatkul(),
                mk.getSks(),
                mk.getSemester()
            };
            model.addRow(row);
        }
    }

    public void simpanMK() {
        try {
            String kode = view.getTFKMK().getText().trim();
            String nama = view.getTFNMK().getText().trim();
            String sksText = view.getTFSKS().getText().trim();
            String semesterText = view.getTFThnK().getText().trim();

            if (kode.isEmpty() || nama.isEmpty() || sksText.isEmpty() || semesterText.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Semua field wajib diisi!");
                return;
            }

            int sks = Integer.parseInt(sksText);
            int semester = Integer.parseInt(semesterText);

            MataKuliah existing = dao.selectByKode(kode);
            if (existing != null) {
                int pilihan = JOptionPane.showConfirmDialog(view,
                        "Kode sudah ada. Ingin mengupdate data yang ada?",
                        "Konfirmasi",
                        JOptionPane.YES_NO_OPTION);
                if (pilihan == JOptionPane.YES_OPTION) {
                    MataKuliah mkUpdate = new MataKuliah(kode, nama, sks, semester);
                    int updated = dao.updateByKode(kode, mkUpdate);
                    if (updated > 0) {
                        JOptionPane.showMessageDialog(view, "Data berhasil diupdate.");
                        tampilDataMataKuliah();
                        kosongkanForm();
                    } else {
                        JOptionPane.showMessageDialog(view, "Gagal mengupdate data.");
                    }
                }
                return;
            }

            MataKuliah mk = new MataKuliah(kode, nama, sks, semester);
            int res = dao.insert(mk);
            if (res > 0) {
                JOptionPane.showMessageDialog(view, "Data Mata Kuliah berhasil disimpan!");
                tampilDataMataKuliah();
                kosongkanForm();
            } else {
                JOptionPane.showMessageDialog(view, "Gagal menyimpan Mata Kuliah.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "SKS dan Semester harus berupa angka!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Terjadi kesalahan: " + e.getMessage());
        }
    }

    public void kosongkanForm() {
        view.getTFKMK().setText("");
        view.getTFNMK().setText("");
        view.getTFSKS().setText("");
        view.getTFThnK().setText("");
        view.getTFKMK().setEnabled(true);
    }
}
