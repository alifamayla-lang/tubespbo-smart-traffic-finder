package com.smarttraffic.view;

import com.smarttraffic.model.Laporan;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class DetailLaporanFrame extends JFrame {
    private int idLaporan;
    private final JTextField txtId = new JTextField(24);
    private final JTextField txtPelapor = new JTextField(24);
    private final JTextField txtJenis = new JTextField(24);
    private final JTextField txtLokasi = new JTextField(24);
    private final JTextField txtDeskripsi = new JTextField(24);
    private final JComboBox<String> cmbStatus = new JComboBox<>(new String[]{"Menunggu", "Diverifikasi", "Diproses", "Selesai"});
    private final JComboBox<String> cmbPetugas = new JComboBox<>();
    private final JButton btnSimpan = new JButton("Simpan");
    private final JButton btnHapus = new JButton("Hapus");
    private final JButton btnBatal = new JButton("Batal");

    public DetailLaporanFrame() {
        initComponents();
        getContentPane().removeAll();
        KioskStyle.applyFrame(this, "SmartTraffic Finder - Detail Laporan");
        setSize(720, 500);
        setMinimumSize(new Dimension(720, 500));

        txtId.setEditable(false);
        txtPelapor.setEditable(false);
        txtJenis.setEditable(false);
        txtLokasi.setEditable(false);
        txtDeskripsi.setEditable(false);
        KioskStyle.styleInput(txtId);
        KioskStyle.styleInput(txtPelapor);
        KioskStyle.styleInput(txtJenis);
        KioskStyle.styleInput(txtLokasi);
        KioskStyle.styleInput(txtDeskripsi);
        KioskStyle.styleInput(cmbStatus);
        KioskStyle.styleInput(cmbPetugas);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        form.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 70, 20, 70));

        addRow(form, 0, "ID Laporan", txtId);
        addRow(form, 1, "Pelapor", txtPelapor);
        addRow(form, 2, "Jenis Insiden", txtJenis);
        addRow(form, 3, "Lokasi", txtLokasi);
        addRow(form, 4, "Deskripsi", txtDeskripsi);
        addRow(form, 5, "Status", cmbStatus);
        addRow(form, 6, "Petugas", cmbPetugas);

        KioskStyle.styleButton(btnSimpan, KioskStyle.COLOR_SUCCESS);
        KioskStyle.styleButton(btnHapus, KioskStyle.COLOR_DANGER);
        KioskStyle.styleButton(btnBatal, KioskStyle.COLOR_DARK);

        JPanel actions = new JPanel();
        actions.setOpaque(false);
        actions.add(btnSimpan);
        actions.add(btnHapus);
        actions.add(btnBatal);

        add(KioskStyle.createHeaderPanel("Detail Laporan"), BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 720, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void addRow(JPanel panel, int row, String label, java.awt.Component input) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = row;
        gbc.insets = new Insets(7, 8, 7, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        JLabel lbl = new JLabel(label);
        lbl.setFont(KioskStyle.FONT_BODY_BOLD);
        lbl.setForeground(KioskStyle.COLOR_TEXT);
        panel.add(lbl, gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        panel.add(input, gbc);
    }

    public void setPetugasList(ArrayList<String> petugasList) {
        cmbPetugas.removeAllItems();
        cmbPetugas.addItem("-");
        for (String nama : petugasList) {
            cmbPetugas.addItem(nama);
        }
    }

    public void setLaporanDetail(Laporan laporan) {
        this.idLaporan = laporan.getIdLaporan();
        txtId.setText("STF-" + laporan.getIdLaporan());
        txtPelapor.setText(laporan.getNamaPelapor());
        txtJenis.setText(laporan.getJenisInsiden());
        txtLokasi.setText(laporan.getLokasi());
        txtDeskripsi.setText(laporan.getDeskripsi());
        cmbStatus.setSelectedItem(laporan.getStatus());
        cmbPetugas.setSelectedItem(laporan.getPetugasLapangan() == null ? "-" : laporan.getPetugasLapangan());
    }

    public Laporan getUpdatedLaporan() {
        String petugas = cmbPetugas.getSelectedItem() == null ? null : cmbPetugas.getSelectedItem().toString();
        if ("-".equals(petugas)) {
            petugas = null;
        }

        Laporan laporan = new Laporan(
                idLaporan,
                txtPelapor.getText(),
                txtJenis.getText(),
                txtLokasi.getText(),
                txtDeskripsi.getText(),
                cmbStatus.getSelectedItem().toString(),
                petugas,
                null
        );
        return laporan;
    }

    public int getIdLaporan() {
        return idLaporan;
    }

    public void addSimpanListener(ActionListener listener) {
        btnSimpan.addActionListener(listener);
    }

    public void addHapusListener(ActionListener listener) {
        btnHapus.addActionListener(listener);
    }

    public void addBatalListener(ActionListener listener) {
        btnBatal.addActionListener(listener);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
