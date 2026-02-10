package pl.garden.patterns.weather;

import pl.garden.model.Plant;
import java.awt.Color;
import java.awt.Graphics2D;

public class SunnyState implements IWeatherState
{
    @Override
    public void affectPlant(Plant plant)
    {
        plant.changeHydration(-0.08);
    }

    @Override
    public double getGardenerSpeedModifier()
    {
        return 3.0;
    }

    @Override
    public String getName()
    {
        return "SŁOŃCE";
    }

    @Override
    public void drawOverlay(Graphics2D g, int width, int height)
    {
        // Brak nakładki, ewentualnie lekka żółta poświata
    }
}