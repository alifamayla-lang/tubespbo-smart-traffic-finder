package com.smarttraffic.controller;

import com.smarttraffic.model.Laporan;
import com.smarttraffic.model.LaporanDAO;
import com.smarttraffic.view.FormLaporanFrame;
import com.smarttraffic.view.HomeFrame;
import com.smarttraffic.view.KonfirmasiFrame;
import javax.swing.JOptionPane;

public class LaporanKioskController {
    private final HomeFrame homeFrame;
    private final FormLaporanFrame formFrame;
    private final KonfirmasiFrame konfirmasiFrame;
    private final LaporanDAO laporanDAO;

    public LaporanKioskController() {
        this.homeFrame = new HomeFrame();
        this.formFrame = new FormLaporanFrame();
        this.konfirmasiFrame = new KonfirmasiFrame();
        this.laporanDAO = new LaporanDAO();
    }

    public void start() {
        homeFrame.setVisible(true);

        homeFrame.addBuatLaporanListener(e -> {
            homeFrame.setVisible(false);
            formFrame.resetForm();
            formFrame.setVisible(true);
        });

        homeFrame.addAdminListener(e -> new AuthAdminController().start());

        formFrame.addSimpanListener(e -> simpanLaporan());
        formFrame.addBatalListener(e -> {
            formFrame.setVisible(false);
            homeFrame.setVisible(true);
        });

        konfirmasiFrame.addLaporanBaruListener(e -> {
            konfirmasiFrame.setVisible(false);
            formFrame.resetForm();
            formFrame.setVisible(true);
        });

        konfirmasiFrame.addSelesaiListener(e -> {
            konfirmasiFrame.setVisible(false);
            homeFrame.setVisible(true);
        });
    }

    private void simpanLaporan() {
        if (!formFrame.isInputValid()) {
            JOptionPane.showMessageDialog(formFrame, "Semua data laporan wajib diisi.");
            return;
        }

        Laporan laporan = formFrame.getLaporanInput();
        try {
            if (laporanDAO.tambah(laporan)) {
                formFrame.setVisible(false);
                konfirmasiFrame.setNomorLaporan(laporan.getIdLaporan());
                konfirmasiFrame.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(formFrame, "Laporan gagal disimpan.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(formFrame, "Database error: " + ex.getMessage());
        }
    }
}
