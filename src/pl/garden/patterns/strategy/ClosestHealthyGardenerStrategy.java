package pl.garden.patterns.strategy;

import pl.garden.model.Gardener;
import pl.garden.model.Plant;
import pl.garden.patterns.state.IdleState;
import java.util.Comparator;
import java.util.List;

public class ClosestHealthyGardenerStrategy implements ITaskAssignmentStrategy
{
    @Override
    public Gardener findGardener(Plant plant, List<Gardener> gardeners)
    {
        return gardeners.stream()
                .filter(g -> g.getEnergy() > 20)
                .min(Comparator.comparingDouble(g -> g.getLocation().distanceTo(plant.getLocation())))
                .orElse(null);
    }
}