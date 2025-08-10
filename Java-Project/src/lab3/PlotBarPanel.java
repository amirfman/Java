package lab3;

import javax.swing.*;
import java.awt.*;

public class PlotBarPanel extends JPanel {
    private BanditModel model;

    public PlotBarPanel(BanditModel model) {
        this.model = model;
        setPreferredSize(new Dimension(400, 200));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int[] counts = model.getPlayCounts();
        if (counts == null || counts.length == 0) return;

        int width = getWidth();
        int height = getHeight();
        int barWidth = width / counts.length;

        // Find maximum count for scaling
        int maxCount = 1;
        for (int count : counts) {
            if (count > maxCount) maxCount = count;
        }

        // Draw bars
        for (int i = 0; i < counts.length; i++) {
            int barHeight = (int)((counts[i] / (double)maxCount) * (height - 30));
            g.setColor(new Color(70, 130, 180));
            g.fillRect(i * barWidth, height - barHeight - 20, barWidth - 2, barHeight);

            // Draw count text
            g.setColor(Color.BLACK);
            g.drawString(String.valueOf(counts[i]), i * barWidth + barWidth/2 - 5, height - 5);

            // Draw bandit number
            g.drawString(String.valueOf(i+1), i * barWidth + barWidth/2 - 5, height - barHeight - 25);
        }

        // Draw title
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Bandit Play Counts", 10, 15);
    }
}