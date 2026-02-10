package pl.garden.patterns.weather;

import pl.garden.model.Plant;
import java.awt.Color;
import java.awt.Graphics2D;
import java.util.Random;

public class StormState implements IWeatherState
{
    private final Random random = new Random();

    @Override
    public void affectPlant(Plant plant)
    {
        plant.changeHydration(0.5);
    }

    @Override
    public double getGardenerSpeedModifier()
    {
        return 1.0;
    }

    @Override
    public String getName()
    {
        return "BURZA";
    }

    @Override
    public void drawOverlay(Graphics2D g, int width, int height)
    {
        g.setColor(new Color(0, 0, 20, 100));
        g.fillRect(0, 0, width, height);

        g.setColor(new Color(200, 200, 255, 100));
        for (int i = 0; i < 300; i++)
        {
            int rx = random.nextInt(width);
            int ry = random.nextInt(height);
            g.drawLine(rx, ry, rx - 5, ry + 15);
        }

        if (random.nextInt(30) == 0)
        {
            g.setColor(new Color(255, 255, 255, 180));
            g.fillRect(0, 0, width, height);
        }
    }
}