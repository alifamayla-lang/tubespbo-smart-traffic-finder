package com.smarttraffic.view;

import com.smarttraffic.model.Laporan;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class FormLaporanFrame extends JFrame {
    private final JTextField txtNamaPelapor = new JTextField(24);
    private final JComboBox<String> cmbJenisInsiden = new JComboBox<>(new String[]{
        "Pilih jenis insiden", "Kemacetan", "Kecelakaan", "Jalan Rusak", "Hambatan Samping"
    });
    private final JTextField txtLokasi = new JTextField(24);
    private final JTextArea txtDeskripsi = new JTextArea(4, 24);
    private final JButton btnSimpan = new JButton("Simpan Laporan");
    private final JButton btnBatal = new JButton("Batal");

    public FormLaporanFrame() {
        initComponents();
        getContentPane().removeAll();
        KioskStyle.applyFrame(this, "SmartTraffic Finder - Form Laporan");
        setMinimumSize(new Dimension(780, 520));

        txtDeskripsi.setLineWrap(true);
        txtDeskripsi.setWrapStyleWord(true);
        KioskStyle.styleInput(txtNamaPelapor);
        KioskStyle.styleInput(cmbJenisInsiden);
        KioskStyle.styleInput(txtLokasi);
        KioskStyle.styleInput(txtDeskripsi);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        form.setBorder(javax.swing.BorderFactory.createEmptyBorder(28, 80, 28, 80));

        addRow(form, 0, "Nama Pelapor", txtNamaPelapor);
        addRow(form, 1, "Jenis Insiden", cmbJenisInsiden);
        addRow(form, 2, "Lokasi", txtLokasi);
        JScrollPane scrollDeskripsi = new JScrollPane(txtDeskripsi);
        KioskStyle.styleInput(scrollDeskripsi);
        addRow(form, 3, "Deskripsi", scrollDeskripsi);

        KioskStyle.styleButton(btnSimpan, KioskStyle.COLOR_PRIMARY);
        KioskStyle.styleButton(btnBatal, KioskStyle.COLOR_DARK);

        JPanel actions = new JPanel();
        actions.setOpaque(false);
        actions.add(btnSimpan);
        actions.add(btnBatal);

        add(KioskStyle.createHeaderPanel("Form Laporan"), BorderLayout.NORTH);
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
            .addGap(0, 850, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 560, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void addRow(JPanel panel, int row, String label, java.awt.Component input) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = row;
        gbc.insets = new Insets(8, 8, 8, 8);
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

    public boolean isInputValid() {
        return !txtNamaPelapor.getText().trim().isEmpty()
                && cmbJenisInsiden.getSelectedIndex() > 0
                && !txtLokasi.getText().trim().isEmpty()
                && !txtDeskripsi.getText().trim().isEmpty();
    }

    public Laporan getLaporanInput() {
        return new Laporan(
                txtNamaPelapor.getText().trim(),
                cmbJenisInsiden.getSelectedItem().toString(),
                txtLokasi.getText().trim(),
                txtDeskripsi.getText().trim()
        );
    }

    public void resetForm() {
        txtNamaPelapor.setText("");
        cmbJenisInsiden.setSelectedIndex(0);
        txtLokasi.setText("");
        txtDeskripsi.setText("");
    }

    public void addSimpanListener(ActionListener listener) {
        btnSimpan.addActionListener(listener);
    }

    public void addBatalListener(ActionListener listener) {
        btnBatal.addActionListener(listener);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
