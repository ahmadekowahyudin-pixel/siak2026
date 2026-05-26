package com.mycompany.siak2026.controller;

import com.mycompany.siak2026.Model.Mahasiswa;
import com.mycompany.siak2026.Model.MahasiswaDAO;
import com.mycompany.siak2026.view.FormMahasiswa;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public final class MahasiswaController {

    private final FormMahasiswa view;
    private final MahasiswaDAO dao;

    public MahasiswaController(FormMahasiswa view) {
        this.view = view;
        this.dao = new MahasiswaDAO();
        tampilDataMahasiswa();
    }

     public void tampilDataMahasiswa() {
        List<Mahasiswa> list = dao.selectAll();
        DefaultTableModel model = (DefaultTableModel) view.getTblMahasiswa().getModel();
        model.setRowCount(0);
        for (Mahasiswa mhs : list) {
            Object[] row = {
                mhs.getNim(),
                mhs.getNama(),
                mhs.getJenisKelamin(),
                mhs.getAlamat()
            };
            model.addRow(row);
        }
    

    }

     public void simpanMahasiswa() {
        String nama = view.getTFNama().getText();
        String nim = view.getTFNIM().getText();
        String alamat = view.getTAAlamat().getText();

        if (nama.isEmpty() || nim.isEmpty() || alamat.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(view, "Nama / NIM / alamat wajib diisi!");
            return;
        }

        String jenisKelamin = view.getRBPria().isSelected() ? "Pria" : "Wanita";

        Mahasiswa mhs = new Mahasiswa(nim, nama, jenisKelamin, alamat);
        int result; // pastikan dao.insert mengembalikan int
        result = dao.insert(mhs);

        if (result > 0) {
            javax.swing.JOptionPane.showMessageDialog(view, "Data berhasil disimpan!");
            tampilDataMahasiswa();
            kosongkanForm();
        } else {
            javax.swing.JOptionPane.showMessageDialog(view, "Data tidak berhasil disimpan!");
        }
    }

    public void kosongkanForm() {
        // Sesuaikan juga bagian ini dengan variabel barumu
        view.getTFNama().setText("");
        view.getTFNIM().setText("");
        view.getTAAlamat().setText("");
        view.getRBPria().setSelected(true);
    }
}
