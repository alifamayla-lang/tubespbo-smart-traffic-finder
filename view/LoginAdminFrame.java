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
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginAdminFrame extends JFrame {
    private final JTextField txtUsername = new JTextField(20);
    private final JPasswordField txtPassword = new JPasswordField(20);
    private final JButton btnLogin = new JButton("Login");
    private final JButton btnBatal = new JButton("Batal");

    public LoginAdminFrame() {
        initComponents();
        getContentPane().removeAll();
        KioskStyle.applyFrame(this, "SmartTraffic Finder - Login Admin");
        setSize(520, 360);
        setMinimumSize(new Dimension(520, 360));
        KioskStyle.styleInput(txtUsername);
        KioskStyle.styleInput(txtPassword);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        form.setBorder(javax.swing.BorderFactory.createEmptyBorder(30, 70, 30, 70));

        addRow(form, 0, "Username", txtUsername);
        addRow(form, 1, "Password", txtPassword);

        KioskStyle.styleButton(btnLogin, KioskStyle.COLOR_PRIMARY);
        KioskStyle.styleButton(btnBatal, KioskStyle.COLOR_DARK);

        JPanel actions = new JPanel();
        actions.setOpaque(false);
        actions.add(btnLogin);
        actions.add(btnBatal);

        add(KioskStyle.createHeaderPanel("Login Admin"), BorderLayout.NORTH);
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
            .addGap(0, 520, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 360, Short.MAX_VALUE)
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

    public String getUsername() {
        return txtUsername.getText().trim();
    }

    public String getPassword() {
        return new String(txtPassword.getPassword());
    }

    public void addLoginListener(ActionListener listener) {
        btnLogin.addActionListener(listener);
    }

    public void addBatalListener(ActionListener listener) {
        btnBatal.addActionListener(listener);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
