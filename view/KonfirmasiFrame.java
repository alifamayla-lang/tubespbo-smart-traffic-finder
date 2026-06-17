package com.smarttraffic.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class KonfirmasiFrame extends JFrame {
    private final JLabel lblNomor = new JLabel("", JLabel.CENTER);
    private final JButton btnLaporanBaru = new JButton("Buat Laporan Lagi");
    private final JButton btnSelesai = new JButton("Selesai");

    public KonfirmasiFrame() {
        initComponents();
        getContentPane().removeAll();
        KioskStyle.applyFrame(this, "SmartTraffic Finder - Konfirmasi");
        setSize(620, 360);
        setMinimumSize(new Dimension(620, 360));

        JLabel title = new JLabel("Laporan Berhasil Dikirim", JLabel.CENTER);
        title.setFont(KioskStyle.FONT_HEADER_LARGE);
        title.setForeground(KioskStyle.COLOR_SUCCESS);

        lblNomor.setFont(KioskStyle.FONT_HEADER_MEDIUM);
        lblNomor.setForeground(KioskStyle.COLOR_TEXT);

        KioskStyle.styleButton(btnLaporanBaru, KioskStyle.COLOR_PRIMARY);
        KioskStyle.styleButton(btnSelesai, KioskStyle.COLOR_DARK);

        JPanel center = new JPanel(new GridLayout(2, 1, 8, 8));
        center.setOpaque(false);
        center.add(title);
        center.add(lblNomor);

        JPanel actions = new JPanel();
        actions.setOpaque(false);
        actions.add(btnLaporanBaru);
        actions.add(btnSelesai);

        add(KioskStyle.createHeaderPanel("Konfirmasi"), BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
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
            .addGap(0, 620, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 360, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void setNomorLaporan(int nomor) {
        lblNomor.setText("Nomor laporan: STF-" + nomor);
    }

    public void addLaporanBaruListener(ActionListener listener) {
        btnLaporanBaru.addActionListener(listener);
    }

    public void addSelesaiListener(ActionListener listener) {
        btnSelesai.addActionListener(listener);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
