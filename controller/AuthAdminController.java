package com.smarttraffic.controller;

import com.smarttraffic.model.Admin;
import com.smarttraffic.model.AdminDAO;
import com.smarttraffic.view.LoginAdminFrame;
import javax.swing.JOptionPane;

public class AuthAdminController {
    private final LoginAdminFrame loginFrame;
    private final AdminDAO adminDAO;

    public AuthAdminController() {
        this.loginFrame = new LoginAdminFrame();
        this.adminDAO = new AdminDAO();
    }

    public void start() {
        loginFrame.setVisible(true);

        loginFrame.addLoginListener(e -> {
            try {
                Admin admin = adminDAO.login(loginFrame.getUsername(), loginFrame.getPassword());
                if (admin != null) {
                    loginFrame.dispose();
                    new LaporanAdminController(admin).start();
                } else {
                    JOptionPane.showMessageDialog(loginFrame, "Username atau password admin salah.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(loginFrame, "Database error: " + ex.getMessage());
            }
        });

        loginFrame.addBatalListener(e -> loginFrame.dispose());
    }
}
