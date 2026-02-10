package pl.garden.view;

import pl.garden.simulation.GardenManager;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame
{

    public MainFrame() {
        GardenManager manager = new GardenManager();
        manager.initialize();

        this.setTitle("Symulator Ogrodu Botanicznego");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        GardenPanel panel = new GardenPanel(manager);
        this.add(panel, BorderLayout.CENTER);

        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);

        Timer timer = new Timer(50, e -> {
            manager.tick();
            panel.repaint();
        });
        timer.start();
    }
}