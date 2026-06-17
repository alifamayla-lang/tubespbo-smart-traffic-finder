package com.smarttraffic.view;

import com.smarttraffic.model.Laporan;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class DashboardAdminFrame extends JFrame {
    private final JLabel lblAdmin = new JLabel();
    private final JComboBox<String> cmbFilter = new JComboBox<>(new String[]{"Semua", "Menunggu", "Diverifikasi", "Diproses", "Selesai"});
    private final JButton btnRefresh = new JButton("Refresh");
    private final JButton btnDetail = new JButton("Detail / Verifikasi");
    private final JButton btnDataLaporan = new JButton("Data Laporan");
    private final JButton btnKeluar = new JButton("Keluar");
    private final JTable table = new JTable();
    private final DefaultTableModel model = new DefaultTableModel(new Object[]{
        "ID", "Pelapor", "Jenis", "Lokasi", "Status", "Petugas", "Tanggal"
    }, 0);

    public DashboardAdminFrame() {
        initComponents();
        getContentPane().removeAll();
        KioskStyle.applyFrame(this, "SmartTraffic Finder - Dashboard Admin");
        setMinimumSize(new Dimension(850, 560));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        table.setModel(model);
        table.setRowHeight(24);
        table.getTableHeader().setFont(KioskStyle.FONT_BODY_BOLD);
        table.setFont(KioskStyle.FONT_BODY);
        KioskStyle.styleInput(cmbFilter);

        KioskStyle.styleButton(btnRefresh, KioskStyle.COLOR_PRIMARY);
        KioskStyle.styleButton(btnDetail, KioskStyle.COLOR_SUCCESS);
        KioskStyle.styleButton(btnDataLaporan, KioskStyle.COLOR_WARNING);
        KioskStyle.styleButton(btnKeluar, KioskStyle.COLOR_DARK);

        JPanel infoBar = new JPanel(new BorderLayout());
        infoBar.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 16, 12, 16));
        infoBar.add(lblAdmin, BorderLayout.WEST);

        JPanel filter = new JPanel();
        JLabel lblFilter = new JLabel("Filter");
        lblFilter.setFont(KioskStyle.FONT_BODY_BOLD);
        lblFilter.setForeground(KioskStyle.COLOR_TEXT);
        filter.add(lblFilter);
        filter.add(cmbFilter);
        filter.add(btnRefresh);
        infoBar.add(filter, BorderLayout.EAST);

        JPanel top = new JPanel(new BorderLayout());
        top.add(KioskStyle.createHeaderPanel("Dashboard Admin"), BorderLayout.NORTH);
        top.add(infoBar, BorderLayout.SOUTH);

        JPanel actions = new JPanel();
        actions.add(btnDetail);
        actions.add(btnDataLaporan);
        actions.add(btnKeluar);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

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

    public void setAdminName(String nama, String role) {
        lblAdmin.setText("Login sebagai: " + nama + " (" + role + ")");
        lblAdmin.setFont(KioskStyle.FONT_BODY_BOLD);
    }

    public JTable getTable() {
        return table;
    }

    public String getFilterStatus() {
        return cmbFilter.getSelectedItem().toString();
    }

    public int getSelectedIdLaporan() {
        int row = table.getSelectedRow();
        if (row < 0) {
            return 0;
        }
        return Integer.parseInt(table.getValueAt(row, 0).toString());
    }

    public void setTabelData(ArrayList<Laporan> list) {
        model.setRowCount(0);
        for (Laporan l : list) {
            model.addRow(new Object[]{
                l.getIdLaporan(),
                l.getNamaPelapor(),
                l.getJenisInsiden(),
                l.getLokasi(),
                l.getStatus(),
                l.getPetugasLapangan() == null ? "-" : l.getPetugasLapangan(),
                l.getTanggalLapor()
            });
        }
    }

    public void addFilterListener(ActionListener listener) {
        cmbFilter.addActionListener(listener);
    }

    public void addRefreshListener(ActionListener listener) {
        btnRefresh.addActionListener(listener);
    }

    public void addDetailListener(ActionListener listener) {
        btnDetail.addActionListener(listener);
    }

    public void addDataLaporanListener(ActionListener listener) {
        btnDataLaporan.addActionListener(listener);
    }

    public void addKeluarListener(ActionListener listener) {
        btnKeluar.addActionListener(listener);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
