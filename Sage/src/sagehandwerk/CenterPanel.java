package sagehandwerk;

import javax.swing.*;
import java.awt.*;

/** Two‑row placeholder area (stats boxes etc.). */
public class CenterPanel extends JPanel {

    public CenterPanel() {
        setLayout(new GridLayout(2, 1, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Upper row – two empty panes
        JPanel left  = new JPanel(new BorderLayout());
        JPanel right = new JPanel(new BorderLayout());
        left.setBorder(BorderFactory.createTitledBorder("Projektstatus (links)"));
        right.setBorder(BorderFactory.createTitledBorder("Projektstatus (rechts)"));

        JPanel upper = new JPanel(new GridLayout(1, 2, 10, 10));
        upper.add(left);
        upper.add(right);

        // Lower row – another placeholder
        JPanel lower = new JPanel(new BorderLayout());
        lower.setBorder(BorderFactory.createTitledBorder("Projektstatus nach Status (unten)"));

        add(upper);
        add(lower);
    }
}
