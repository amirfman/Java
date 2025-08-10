package sagehandwerk;

import javax.swing.*;
import java.awt.*;

/** Left‑hand navigation / action bar. */
public class SidebarPanel extends JPanel {

    private final JButton projektAnlegenBtn = new JButton("Projekt anlegen");

    public SidebarPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(200, 0));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(new JButton("Cockpit"));
        add(new JButton("Firma"));
        add(new JButton("Auswertungen"));
        add(new JButton("Online Services"));

        add(Box.createVerticalStrut(20));

        JLabel std = new JLabel("Standard");
        std.setFont(std.getFont().deriveFont(Font.BOLD));
        add(std);
        add(Box.createVerticalStrut(5));

        add(new JButton("Kunden anlegen…"));
        add(new JButton("Material anlegen…"));
        add(projektAnlegenBtn);
    }

    /** Expose the button so main class can attach logic. */
    public JButton getProjektAnlegenButton() {
        return projektAnlegenBtn;
    }
}
