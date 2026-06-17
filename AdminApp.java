package com.smarttraffic;

import com.smarttraffic.controller.AuthAdminController;
import com.smarttraffic.view.KioskStyle;
import javax.swing.SwingUtilities;

public class AdminApp {

    public static void main(String[] args) {
        KioskStyle.setupLookAndFeel();
        SwingUtilities.invokeLater(() -> new AuthAdminController().start());
    }
}
