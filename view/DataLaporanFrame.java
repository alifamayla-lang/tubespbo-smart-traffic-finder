package com.smarttraffic.view;

import com.smarttraffic.model.Laporan;
import com.smarttraffic.model.LaporanDAO;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class DataLaporanFrame extends JFrame {
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{
        "ID", "Pelapor", "Jenis", "Lokasi", "Deskripsi", "Status", "Petugas", "Tanggal"
    }, 0);
    private final JTable table = new JTable(model);
    private final JButton btnRefresh = new JButton("Refresh");
    private final LaporanDAO laporanDAO = new LaporanDAO();

    public DataLaporanFrame() {
        initComponents();
        getContentPane().removeAll();
        KioskStyle.applyFrame(this, "SmartTraffic Finder - Data Laporan");
        setMinimumSize(new Dimension(850, 560));
        table.setRowHeight(24);
        table.getTableHeader().setFont(KioskStyle.FONT_BODY_BOLD);
        table.setFont(KioskStyle.FONT_BODY);
        KioskStyle.styleButton(btnRefresh, KioskStyle.COLOR_PRIMARY);
        btnRefresh.addActionListener(e -> loadData());

        JPanel actions = new JPanel();
        actions.add(btnRefresh);

        add(KioskStyle.createHeaderPanel("Data Laporan"), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);

        loadData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 850, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 560, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void loadData() {
        try {
            ArrayList<Laporan> list = laporanDAO.cariSemua();
            model.setRowCount(0);
            for (Laporan l : list) {
                model.addRow(new Object[]{
                    "STF-" + l.getIdLaporan(),
                    l.getNamaPelapor(),
                    l.getJenisInsiden(),
                    l.getLokasi(),
                    l.getDeskripsi(),
                    l.getStatus(),
                    l.getPetugasLapangan() == null ? "-" : l.getPetugasLapangan(),
                    l.getTanggalLapor()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + ex.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
