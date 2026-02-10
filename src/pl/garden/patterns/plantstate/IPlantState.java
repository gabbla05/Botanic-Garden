package pl.garden.patterns.plantstate;

import pl.garden.model.Plant;
import java.awt.Color;

public interface IPlantState
{
    void handleTick(Plant plant);
    String getName();
    Color getColor();
    boolean needsHelp();
}