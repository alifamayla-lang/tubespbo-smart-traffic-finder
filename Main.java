package com.smarttraffic;

import com.smarttraffic.controller.AuthAdminController;
import com.smarttraffic.controller.LaporanKioskController;
import com.smarttraffic.view.DataLaporanFrame;
import com.smarttraffic.view.KioskStyle;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class Main extends JFrame {

    public Main() {
        KioskStyle.applyFrame(this, "SmartTraffic Finder");
        setSize(620, 430);
        setMinimumSize(new Dimension(620, 430));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title = new JLabel("SmartTraffic Finder", JLabel.CENTER);
        title.setFont(KioskStyle.FONT_HEADER_LARGE);
        title.setForeground(KioskStyle.COLOR_PRIMARY);

        JButton btnKiosk = new JButton("Smart Traffic Finder");
        JButton btnAdmin = new JButton("Admin Verifikasi");
        JButton btnData = new JButton("Data Laporan");

        KioskStyle.styleButton(btnKiosk, KioskStyle.COLOR_PRIMARY);
        KioskStyle.styleButton(btnAdmin, KioskStyle.COLOR_DARK);
        KioskStyle.styleButton(btnData, KioskStyle.COLOR_SUCCESS);

        btnKiosk.addActionListener(e -> new LaporanKioskController().start());
        btnAdmin.addActionListener(e -> new AuthAdminController().start());
        btnData.addActionListener(e -> new DataLaporanFrame().setVisible(true));

        Dimension buttonSize = new Dimension(500, 52);
        btnKiosk.setPreferredSize(buttonSize);
        btnAdmin.setPreferredSize(buttonSize);
        btnData.setPreferredSize(buttonSize);

        JPanel menu = new JPanel(new GridBagLayout());
        menu.setOpaque(false);
        menu.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 60, 34, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 18, 0);
        menu.add(title, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 12, 0);
        menu.add(btnKiosk, gbc);

        gbc.gridy = 2;
        menu.add(btnAdmin, gbc);

        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 0, 0);
        menu.add(btnData, gbc);

        add(KioskStyle.createHeaderPanel("Menu Utama"), BorderLayout.NORTH);
        add(menu, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        KioskStyle.setupLookAndFeel();
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
