package pl.garden.patterns.plantstate;

import pl.garden.model.Plant;
import java.awt.Color;

public class ThirstyState implements IPlantState
{
    @Override
    public void handleTick(Plant plant)
    {
        if (plant.getHydrationLevel() <= 0)
        {
            plant.setState(new DeadState());
        }

        else if (plant.getHydrationLevel() > 80)
        {
            plant.setState(new HealthyState());
        }
    }

    @Override
    public String getName()
    {
        return "PIĆ!";
    }

    @Override
    public Color getColor()
    {
        return Color.YELLOW;
    }

    @Override
    public boolean needsHelp()
    {
        return true;
    }
}