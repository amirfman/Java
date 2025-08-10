package sagehandwerk;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/** Customer table plus single input bar where text is pasted. */
public class BottomPanel extends JPanel {

    private final JTextField pasteField = new JTextField();

    public BottomPanel() {
        setLayout(new BorderLayout());

        JLabel sel = new JLabel(
                "Wählen Sie bitte einen Kunden aus… (100 Sätze gefunden – es sind möglicherweise weitere Sätze vorhanden)");
        add(sel, BorderLayout.NORTH);

        // Dummy data
        String[] cols = {"Berechnung", "Name", "Nummer", "Oberbegriff", "Ort", "Plz"};
        Object[][] rows = {
                {"Heimstätten E", "Zionskirchstr. 45", "25143020", "Berlin", "Berlin", "10119"},
                {"Heimstätten E", "Zionskirchstr. 45", "35143020", "Berlin", "Berlin", "10999"},
                {"Heimstätten E", "Yorckstraße 22",    "26003001", "Berlin", "Berlin", "10965"},
        };
        JTable table = new JTable(new DefaultTableModel(rows, cols));
        add(new JScrollPane(table), BorderLayout.CENTER);

        add(pasteField, BorderLayout.SOUTH);
    }

    /** Called by the main app when "Projekt anlegen" is triggered. */
    public void pasteText(String txt) {
        pasteField.setText(txt);
        pasteField.requestFocus();
    }
}
