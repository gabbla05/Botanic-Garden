package pl.garden.patterns.weather;

import pl.garden.model.Plant;
import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Random;

public class RainyState implements IWeatherState
{
    private final Random random = new Random();

    @Override
    public void affectPlant(Plant plant)
    {
        plant.changeHydration(0.2);
    }

    @Override
    public double getGardenerSpeedModifier()
    {
        return 2.0;
    }

    @Override
    public String getName()
    {
        return "DESZCZ";
    }

    @Override
    public void drawOverlay(Graphics2D g, int width, int height)
    {
        g.setColor(new Color(0, 0, 100, 30));
        g.fillRect(0, 0, width, height);

        g.setColor(new Color(200, 200, 255, 150));
        for (int i = 0; i < 100; i++)
        {
            int rx = random.nextInt(width);
            int ry = random.nextInt(height);
            g.drawLine(rx, ry, rx - 2, ry + 10);
        }
    }
}