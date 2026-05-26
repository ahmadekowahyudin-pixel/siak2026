package com.mycompany.siak2026.controller;

import com.mycompany.siak2026.Model.Dosen;
import com.mycompany.siak2026.Model.DosenDAO;
import com.mycompany.siak2026.view.FormDosen;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public final class DosenController {
  private final FormDosen view;
    private final DosenDAO dao;

    public DosenController(FormDosen view) {
        this.view = view;
        this.dao = new DosenDAO();
        tampilDataDosen();
    }

    public void tampilDataDosen() {
        List<Dosen> list = dao.selectAll();
        DefaultTableModel model = (DefaultTableModel) view.getTblDosen().getModel();
        model.setRowCount(0);
        for (Dosen d : list) {
            Object[] row = {
                d.getId(),
                d.getNip(),
                d.getNamaDosen(),
                d.getAlamat()
            };
            model.addRow(row);
        }
    }

    
    public void hapusDosen() {
        String nip = view.getTFNIP().getText();
        if (dao.delete(nip) > 0) {
            JOptionPane.showMessageDialog(view, "Data berhasil dihapus!");
            kosongkanForm();
        }
    }

    public void kosongkanForm() {
        view.getTFNIP().setText("");
        view.getTFNamaDosen().setText("");
    }

    public void simpanDosen() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
