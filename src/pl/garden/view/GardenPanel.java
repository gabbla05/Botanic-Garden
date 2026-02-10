package pl.garden.view;

import pl.garden.model.*;
import pl.garden.patterns.state.IdleState;
import pl.garden.simulation.GardenManager;
import pl.garden.patterns.weather.IWeatherState;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class GardenPanel extends JPanel
{
    private final GardenManager manager;
    private Map<String, BufferedImage> images = new HashMap<>();
    private final Random random = new Random();

    private static final int TILE_SIZE = 80;
    private static final int HOUSE_X = 10;
    private static final int HOUSE_Y = 10;

    private int[][] grassDecals;

    public GardenPanel(GardenManager manager)
    {
        this.manager = manager;
        this.setPreferredSize(new Dimension(800, 600));
        loadImages();
        generateDecorations();
    }

    private void generateDecorations()
    {
        grassDecals = new int[15][2];
        for(int i=0; i<15; i++)
        {
            grassDecals[i][0] = random.nextInt(750);
            grassDecals[i][1] = random.nextInt(550);
        }
    }

    private void loadImages()
    {
        loadImage("house", "/resources/house.png");
        loadImage("gardener", "/resources/gardener.png");
        loadImage("tree", "/resources/tree.png");
        loadImage("grass_decal", "/resources/grass.png");
        loadImage("tulip", "/resources/tulip.png");
        loadImage("daisy", "/resources/daisy.png");
        loadImage("lily", "/resources/lily.png");
    }

    private void loadImage(String key, String path)
    {
        try
        {
            InputStream is = getClass().getResourceAsStream(path);
            if (is != null) images.put(key, ImageIO.read(is));
        } catch (IOException e) { e.printStackTrace(); }
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(new Color(110, 180, 110));
        g2d.fillRect(0, 0, getWidth(), getHeight());

        BufferedImage grassImg = images.get("grass_decal");
        if (grassImg != null)
        {
            for (int[] coord : grassDecals)
            {
                g2d.drawImage(grassImg, coord[0], coord[1], 64, 64, null);
            }
        }

        List<RenderItem> renderQueue = new ArrayList<>();

        renderQueue.add(new RenderItem(HOUSE_Y + 140, (gfx) -> {
            BufferedImage houseImg = images.get("house");
            if (houseImg != null) gfx.drawImage(houseImg, HOUSE_X, HOUSE_Y, 160, 160, null);
        }));

        BufferedImage treeImg = images.get("tree");
        if (treeImg != null)
        {
            for (Coordinates coord : manager.getTreeLocations())
            {
                renderQueue.add(new RenderItem((int)coord.getY(), (gfx) -> {
                    gfx.drawImage(treeImg, (int)coord.getX() - 80, (int)coord.getY() - 200, 160, 240, null);
                }));
            }
        }

        for (Plant p : manager.getPlants())
        {
            renderQueue.add(new RenderItem((int)p.getLocation().getY(), (gfx) -> drawPlant(gfx, p)));
        }

        for (Gardener gard : manager.getGardeners())
        {
            boolean atHome = gard.getLocation().distanceTo(new Coordinates(60, 60)) < 40.0;
            if (gard.getState() instanceof IdleState && atHome) continue;
            renderQueue.add(new RenderItem((int)gard.getLocation().getY(), (gfx) -> drawGardener(gfx, gard)));
        }

        Collections.sort(renderQueue);

        for (RenderItem item : renderQueue)
        {
            item.draw(g2d);
        }

        drawWeatherOverlay(g2d);
    }

    private void drawWeatherOverlay(Graphics2D g)
    {
        IWeatherState wx = manager.getWeatherManager().getCurrentState();

        wx.drawOverlay(g, getWidth(), getHeight());

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("Pogoda: " + wx.getName(), getWidth() - 200, 30);
    }

    private void drawPlant(Graphics2D g, Plant p) {
        int x = (int) p.getLocation().getX() - TILE_SIZE/2;
        int y = (int) p.getLocation().getY() - TILE_SIZE/2;

        String key = "tulip";
        if (p instanceof Daisy) key = "daisy";
        else if (p instanceof Lily) key = "lily";

        BufferedImage img = images.get(key);
        if (img != null)
        {
            g.drawImage(img, x, y - 10, TILE_SIZE, TILE_SIZE, null);
        }
        else
        {
            g.setColor(Color.MAGENTA);
            g.fillOval(x + 20, y + 20, 40, 40);
        }

        drawPlantStatus(g, x + 10, y - 20, p);
    }

    private void drawPlantStatus(Graphics2D g, int x, int y, Plant p)
    {
        int barW = 60;
        int barH = 8;

        Color fillColor = p.getState().getColor();

        g.setColor(Color.WHITE); g.drawRect(x - 1, y - 1, barW + 1, barH + 1);
        g.setColor(new Color(255, 100, 100)); g.fillRect(x, y, barW, barH);

        int greenW = (int) (barW * (p.getHydrationLevel() / 100.0));
        g.setColor(fillColor);
        g.fillRect(x, y, greenW, barH);
        g.setColor(Color.BLACK); g.drawRect(x, y, barW, barH);

        String label = p.getState().getName();

        if (!label.isEmpty())
        {
            g.setFont(new Font("Arial", Font.BOLD, 12));
            g.setColor(Color.BLACK); g.drawString(label, x + 2, y - 2);
            g.setColor(Color.WHITE); g.drawString(label, x, y - 4);
        }
    }

    private void drawGardener(Graphics2D g, Gardener gard)
    {
        int x = (int) gard.getLocation().getX() - TILE_SIZE/2;
        int y = (int) gard.getLocation().getY() - TILE_SIZE/2;

        BufferedImage img = images.get("gardener");
        if (img != null) g.drawImage(img, x, y - 25, TILE_SIZE, TILE_SIZE, null);
        else { g.setColor(Color.BLUE); g.fillRect(x + 20, y + 20, 40, 40); }

        drawBar(g, x + 10, y - 35, gard.getEnergy(), new Color(100, 200, 255), new Color(100, 100, 100));

        g.setColor(Color.WHITE); g.setFont(new Font("Arial", Font.BOLD, 14));
        g.setColor(Color.BLACK); g.drawString(gard.toString(), x + 12, y + 62);
        g.setColor(Color.WHITE); g.drawString(gard.toString(), x + 10, y + 60);
    }

    private void drawBar(Graphics2D g, int x, int y, double percentage, Color full, Color empty)
    {
        int barW = 60; int barH = 8;
        g.setColor(Color.WHITE); g.drawRect(x - 1, y - 1, barW + 1, barH + 1);
        g.setColor(empty); g.fillRect(x, y, barW, barH);
        int fillW = (int) (barW * (percentage / 100.0));
        g.setColor(full); g.fillRect(x, y, fillW, barH);
        g.setColor(Color.BLACK); g.drawRect(x, y, barW, barH);
    }

    private static class RenderItem implements Comparable<RenderItem>
    {
        int y;
        RenderAction action;
        public RenderItem(int y, RenderAction action) { this.y = y; this.action = action; }
        public void draw(Graphics2D g) { action.draw(g); }
        @Override
        public int compareTo(RenderItem o) { return Integer.compare(this.y, o.y); }
    }

    private interface RenderAction { void draw(Graphics2D g); }
}