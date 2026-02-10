package pl.garden.patterns.weather;

import pl.garden.model.Plant;
import java.awt.Color;
import java.awt.Graphics2D;

public interface IWeatherState
{
    void affectPlant(Plant plant);
    double getGardenerSpeedModifier();
    String getName();
    void drawOverlay(Graphics2D g, int width, int height);
}