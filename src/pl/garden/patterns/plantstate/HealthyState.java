package pl.garden.patterns.plantstate;

import pl.garden.model.Plant;
import java.awt.Color;
import java.util.Random;

public class HealthyState implements IPlantState
{
    private final Random random = new Random();

    @Override
    public void handleTick(Plant plant)
    {
        if (random.nextDouble() < 0.002)
        {
            plant.setState(new WeedyState());
        }
        else if (random.nextDouble() < 0.001)
        {
            plant.setState(new InfestedState());
        }

        if (plant.getHydrationLevel() < 30)
        {
            plant.setState(new ThirstyState());
        }
    }

    @Override
    public String getName()
    {
        return "";
    }

    @Override
    public Color getColor()
    {
        return new Color(100, 255, 100);
    }

    @Override
    public boolean needsHelp()
    {
        return false;
    }
}