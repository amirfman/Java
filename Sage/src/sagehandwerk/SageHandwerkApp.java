package sagehandwerk;

import javax.swing.*;
import java.awt.*;

/** Application launcher and top‑level wiring. */
public class SageHandwerkApp {

    public static void main(String[] args) {
        // ---------- Frame ----------
        JFrame frame = new JFrame(
                "Sage SDC Handwerk Professional | eigener Mandant (1) | [Registerzentrum]");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1400, 900);
        frame.setLocationRelativeTo(null);

        // ---------- Panels ----------
        SidebarPanel      sidebar   = new SidebarPanel();
        BannerPanel       banner    = new BannerPanel();
        CenterPanel       center    = new CenterPanel();
        BottomPanel       bottom    = new BottomPanel();
        MiniCalendarPanel calendar  = new MiniCalendarPanel();

        // ---------- Layout root ----------
        JPanel root = new JPanel(new BorderLayout());
        root.add(sidebar,   BorderLayout.WEST);
        root.add(banner,    BorderLayout.NORTH);
        root.add(center,    BorderLayout.CENTER);
        root.add(bottom,    BorderLayout.SOUTH);
        root.add(calendar,  BorderLayout.EAST);

        frame.setContentPane(root);
        frame.setVisible(true);

        /* Connect behaviour:
           Clicking "Projekt anlegen" pastes text in the bottom bar. */
        sidebar.getProjektAnlegenButton().addActionListener(e ->
                bottom.pasteText("Neues Projekt angelegt am " + java.time.LocalDate.now())
        );
    }
}
