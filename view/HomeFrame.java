package com.smarttraffic.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class HomeFrame extends JFrame {
    private final JButton btnBuatLaporan = new JButton("Buat Laporan");
    private final JButton btnAdmin = new JButton("Masuk Admin");

    public HomeFrame() {
        initComponents();
        getContentPane().removeAll();
        KioskStyle.applyFrame(this, "SmartTraffic Finder - Kiosk");
        setMinimumSize(new Dimension(760, 520));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title = new JLabel("Pelaporan Insiden Lalu Lintas", JLabel.CENTER);
        title.setFont(KioskStyle.FONT_HEADER_LARGE);
        title.setForeground(KioskStyle.COLOR_TEXT);

        JLabel subtitle = new JLabel("Laporkan kemacetan, kecelakaan, jalan rusak, atau hambatan samping.", JLabel.CENTER);
        subtitle.setFont(KioskStyle.FONT_BODY);
        subtitle.setForeground(KioskStyle.COLOR_MUTED);

        KioskStyle.styleButton(btnBuatLaporan, KioskStyle.COLOR_PRIMARY);
        KioskStyle.styleButton(btnAdmin, KioskStyle.COLOR_DARK);
        btnBuatLaporan.setPreferredSize(new Dimension(280, 48));
        btnAdmin.setPreferredSize(new Dimension(280, 48));

        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 40, 8, 40);

        gbc.gridy = 0;
        center.add(title, gbc);
        gbc.gridy = 1;
        center.add(subtitle, gbc);
        gbc.gridy = 2;
        gbc.insets = new Insets(28, 40, 8, 40);
        center.add(btnBuatLaporan, gbc);
        gbc.gridy = 3;
        gbc.insets = new Insets(8, 40, 8, 40);
        center.add(btnAdmin, gbc);

        add(KioskStyle.createHeaderPanel("Kiosk Pelapor"), BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(KioskStyle.createFooterPanel(), BorderLayout.SOUTH);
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

    public void addBuatLaporanListener(ActionListener listener) {
        btnBuatLaporan.addActionListener(listener);
    }

    public void addAdminListener(ActionListener listener) {
        btnAdmin.addActionListener(listener);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
