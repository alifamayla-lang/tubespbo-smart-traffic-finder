package com.smarttraffic;

import com.smarttraffic.controller.LaporanKioskController;
import com.smarttraffic.view.KioskStyle;
import javax.swing.SwingUtilities;

public class KioskApp {

    public static void main(String[] args) {
        KioskStyle.setupLookAndFeel();
        SwingUtilities.invokeLater(() -> new LaporanKioskController().start());
    }
}
