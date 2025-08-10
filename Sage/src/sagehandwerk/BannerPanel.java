package sagehandwerk;

import javax.swing.*;
import java.awt.*;

/** Dark header with the Sage Handwerk title. */
public class BannerPanel extends JPanel {

    public BannerPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(36, 36, 36));
        setPreferredSize(new Dimension(0, 120));

        JLabel title = new JLabel("Sage Handwerk", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 32));

        add(title, BorderLayout.CENTER);
    }
}
