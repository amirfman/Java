package lab3;

import javax.swing.*;
import java.awt.*;

public class PlotPanel extends JPanel {
    private BanditModel model;

    public PlotPanel(BanditModel model) {
        this.model = model;
        setPreferredSize(new Dimension(400, 200));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        double[] history = model.getMoneyHistory();
        if (history == null || history.length == 0) return;

        int width = getWidth();
        int height = getHeight();

        // Find min/max values for scaling
        double min = history[0], max = history[0];
        for (double value : history) {
            if (value < min) min = value;
            if (value > max) max = value;
        }

        // Add some padding
        double range = max - min;
        if (range < 10) range = 10;
        min -= range * 0.1;
        max += range * 0.1;
        range = max - min;

        // Draw axes
        g.setColor(Color.BLACK);
        g.drawLine(50, height - 30, width - 20, height - 30); // x-axis
        g.drawLine(50, height - 30, 50, 20); // y-axis

        // Draw labels
        g.drawString("0", 45, height - 15);
        g.drawString(String.valueOf(history.length-1), width - 25, height - 15);
        g.drawString(String.format("%.1f", max), 5, 20);
        g.drawString(String.format("%.1f", min), 5, height - 30);

        // Draw money line
        g.setColor(new Color(50, 150, 50));
        int prevX = 50, prevY = height - 30;
        for (int i = 0; i < history.length; i++) {
            int x = 50 + (int)((i / (double)(history.length-1)) * (width - 70));
            int y = height - 30 - (int)((history[i] - min) / range * (height - 50));

            if (i > 0) {
                g.drawLine(prevX, prevY, x, y);
            }

            prevX = x;
            prevY = y;
        }

        // Draw title
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString("Money Over Time", 10, 15);
    }
}