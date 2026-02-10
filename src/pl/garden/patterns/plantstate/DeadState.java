package pl.garden.patterns.plantstate;

import pl.garden.model.Plant;
import java.awt.Color;

public class DeadState implements IPlantState
{
    @Override
    public void handleTick(Plant plant)
    {
        plant.setHydrationLevel(0);
    }

    @Override
    public String getName()
    {
        return "TRUP";
    }

    @Override
    public Color getColor()
    {
        return Color.BLACK;
    }

    @Override
    public boolean needsHelp()
    {
        return false;
    }
}