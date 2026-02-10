package pl.garden.patterns.plantstate;

import pl.garden.model.Plant;
import java.awt.Color;

public class InfestedState implements IPlantState
{
    @Override
    public void handleTick(Plant plant)
    {
        plant.changeHydration(-0.1);

        if (plant.getHydrationLevel() <= 0)
        {
            plant.setState(new DeadState());
        }
    }

    @Override
    public String getName()
    {
        return "ROBAKI";
    }

    @Override
    public Color getColor()
    {
        return new Color(255, 140, 0);
    }

    @Override
    public boolean needsHelp()
    {
        return true;
    }
}