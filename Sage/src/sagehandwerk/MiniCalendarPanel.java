package sagehandwerk;

import javax.swing.*;
import java.awt.*;

/** Lightweight month calendar with no external libraries. */
public class MiniCalendarPanel extends JPanel {

    public MiniCalendarPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(250, 0));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        java.time.LocalDate today = java.time.LocalDate.now();
        java.time.YearMonth ym    = java.time.YearMonth.from(today);

        // Heading
        JLabel month = new JLabel(
                ym.getMonth().toString() + " " + ym.getYear(), SwingConstants.CENTER);
        add(month);
        add(Box.createVerticalStrut(5));

        // Grid 7×n
        JPanel grid = new JPanel(new GridLayout(0, 7));
        String[] dow = {"Mo", "Di", "Mi", "Do", "Fr", "Sa", "So"};
        for (String d : dow) grid.add(new JLabel(d, SwingConstants.CENTER));

        int lead = ym.atDay(1).getDayOfWeek().getValue() % 7; // Monday‑first
        for (int i = 0; i < lead; i++) grid.add(new JLabel(""));

        for (int day = 1; day <= ym.lengthOfMonth(); day++) {
            JLabel cell = new JLabel(String.valueOf(day), SwingConstants.CENTER);
            if (day == today.getDayOfMonth()) cell.setFont(cell.getFont().deriveFont(Font.BOLD));
            grid.add(cell);
        }
        add(grid);

        // Dummy appointments list
        add(Box.createVerticalStrut(8));
        add(new JLabel("Termine:", SwingConstants.LEFT));
        JTextArea appts = new JTextArea(
                "11:00 – Berlin Punkte\n12:30 – OG Haus\n14:00 – Wechsel…");
        appts.setEditable(false);
        add(new JScrollPane(appts));
    }
}
