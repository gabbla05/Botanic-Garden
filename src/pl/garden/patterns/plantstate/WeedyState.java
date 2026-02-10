package pl.garden.patterns.plantstate;

import pl.garden.model.Plant;
import java.awt.Color;

public class WeedyState implements IPlantState
{
    @Override
    public void handleTick(Plant plant)
    {
        plant.changeHydration(-0.05);

        if (plant.getHydrationLevel() <= 0)
        {
            plant.setState(new DeadState());
        }
    }

    @Override
    public String getName()
    {
        return "CHWAST";
    }

    @Override
    public Color getColor()
    {
        return new Color(150, 0, 200);
    }

    @Override
    public boolean needsHelp()
    {
        return true;
    }
}