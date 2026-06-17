package com.smarttraffic.controller;

import com.smarttraffic.model.Admin;
import com.smarttraffic.model.Laporan;
import com.smarttraffic.model.LaporanDAO;
import com.smarttraffic.view.DashboardAdminFrame;
import com.smarttraffic.view.DataLaporanFrame;
import com.smarttraffic.view.DetailLaporanFrame;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class LaporanAdminController {
    private final Admin currentAdmin;
    private final DashboardAdminFrame dashboardFrame;
    private final DetailLaporanFrame detailFrame;
    private final LaporanDAO laporanDAO;

    public LaporanAdminController(Admin admin) {
        this.currentAdmin = admin;
        this.dashboardFrame = new DashboardAdminFrame();
        this.detailFrame = new DetailLaporanFrame();
        this.laporanDAO = new LaporanDAO();
    }

    public void start() {
        dashboardFrame.setAdminName(currentAdmin.getNama(), currentAdmin.getRole());
        isiPetugas();
        refreshTable();
        dashboardFrame.setVisible(true);

        dashboardFrame.addFilterListener(e -> refreshTable());
        dashboardFrame.addRefreshListener(e -> refreshTable());
        dashboardFrame.addDetailListener(e -> openSelectedDetail());
        dashboardFrame.addDataLaporanListener(e -> new DataLaporanFrame().setVisible(true));
        dashboardFrame.addKeluarListener(e -> {
            dashboardFrame.dispose();
            new AuthAdminController().start();
        });

        dashboardFrame.getTable().addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    openSelectedDetail();
                }
            }
        });

        detailFrame.addSimpanListener(e -> simpanDetail());
        detailFrame.addHapusListener(e -> hapusLaporan());
        detailFrame.addBatalListener(e -> detailFrame.setVisible(false));
    }

    private void refreshTable() {
        try {
            ArrayList<Laporan> list = laporanDAO.cariBerdasarkanStatus(dashboardFrame.getFilterStatus());
            dashboardFrame.setTabelData(list);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(dashboardFrame, "Error mengambil data: " + ex.getMessage());
        }
    }

    private void isiPetugas() {
        try {
            detailFrame.setPetugasList(laporanDAO.cariPetugas());
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(dashboardFrame, "Error mengambil data petugas: " + ex.getMessage());
        }
    }

    private void openSelectedDetail() {
        int id = dashboardFrame.getSelectedIdLaporan();
        if (id <= 0) {
            JOptionPane.showMessageDialog(dashboardFrame, "Pilih laporan dulu.");
            return;
        }

        try {
            Laporan laporan = laporanDAO.cariById(id);
            if (laporan != null) {
                detailFrame.setLaporanDetail(laporan);
                detailFrame.setVisible(true);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(dashboardFrame, "Error mengambil detail: " + ex.getMessage());
        }
    }

    private void simpanDetail() {
        Laporan laporan = detailFrame.getUpdatedLaporan();
        try {
            if (laporanDAO.ubah(laporan)) {
                JOptionPane.showMessageDialog(detailFrame, "Laporan berhasil diverifikasi dan petugas ditugaskan.");
                detailFrame.setVisible(false);
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(detailFrame, "Gagal menyimpan perubahan.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(detailFrame, "Database error: " + ex.getMessage());
        }
    }

    private void hapusLaporan() {
        int id = detailFrame.getIdLaporan();
        int confirm = JOptionPane.showConfirmDialog(
                detailFrame,
                "Hapus laporan ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (laporanDAO.hapus(id)) {
                JOptionPane.showMessageDialog(detailFrame, "Laporan berhasil dihapus.");
                detailFrame.setVisible(false);
                refreshTable();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(detailFrame, "Database error: " + ex.getMessage());
        }
    }
}
