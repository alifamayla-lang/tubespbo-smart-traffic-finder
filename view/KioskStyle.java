package com.smarttraffic.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicButtonUI;

public class KioskStyle {
    public static final Color COLOR_PRIMARY = new Color(37, 99, 235);
    public static final Color COLOR_SECONDARY = new Color(125, 211, 252);
    public static final Color COLOR_SUCCESS = new Color(22, 163, 74);
    public static final Color COLOR_WARNING = new Color(245, 158, 11);
    public static final Color COLOR_DANGER = new Color(220, 38, 38);
    public static final Color COLOR_DARK = new Color(15, 23, 42);
    public static final Color COLOR_BG = new Color(248, 250, 252);
    public static final Color COLOR_TEXT = new Color(30, 41, 59);
    public static final Color COLOR_MUTED = new Color(100, 116, 139);

    public static final Font FONT_HEADER_LARGE = new Font("Segoe UI", Font.BOLD, 30);
    public static final Font FONT_HEADER_MEDIUM = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font FONT_BODY = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_BODY_BOLD = new Font("Segoe UI", Font.BOLD, 14);

    public static void setupLookAndFeel() {
        try {
            Class<?> flatLight = Class.forName("com.formdev.flatlaf.FlatLightLaf");
            flatLight.getMethod("setup").invoke(null);
        } catch (Exception ignored) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignoredAgain) {
            }
        }
    }

    public static void applyFrame(JFrame frame, String title) {
        frame.setTitle(title);
        frame.setSize(850, 560);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().setBackground(COLOR_BG);
        frame.setLayout(new BorderLayout());
    }

    public static JPanel createHeaderPanel(String subtitle) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(COLOR_PRIMARY);
        panel.setBorder(new EmptyBorder(16, 24, 16, 24));

        JLabel title = new JLabel("SmartTraffic Finder");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Color.WHITE);

        JLabel sub = new JLabel(subtitle.toUpperCase());
        sub.setFont(new Font("Segoe UI", Font.BOLD, 12));
        sub.setForeground(COLOR_SECONDARY);

        JPanel text = new JPanel(new java.awt.GridLayout(2, 1));
        text.setOpaque(false);
        text.add(title);
        text.add(sub);

        panel.add(text, BorderLayout.WEST);
        return panel;
    }

    public static JPanel createFooterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel copy = new JLabel("2026 SmartTraffic Finder - Sistem laporan insiden lalu lintas.");
        copy.setFont(FONT_BODY);
        copy.setForeground(COLOR_MUTED);
        panel.add(copy, BorderLayout.WEST);
        return panel;
    }

    public static void styleInput(JComponent input) {
        input.setFont(FONT_BODY);
        input.setForeground(COLOR_TEXT);
        input.setBackground(Color.WHITE);
        input.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(148, 163, 184)),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
    }

    public static void styleButton(JButton button, Color color) {
        button.setUI(new BasicButtonUI());
        button.setFont(FONT_BODY_BOLD);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.darker()),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));

        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(color.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });
    }
}
