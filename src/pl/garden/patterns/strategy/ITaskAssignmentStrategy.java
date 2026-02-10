package pl.garden.patterns.strategy;

import pl.garden.model.Gardener;
import pl.garden.model.Plant;
import java.util.List;

public interface ITaskAssignmentStrategy
{
    Gardener findGardener(Plant plant, List<Gardener> gardeners);
}