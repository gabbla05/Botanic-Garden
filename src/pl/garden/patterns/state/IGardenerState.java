package pl.garden.patterns.state;

import pl.garden.model.Gardener;

public interface IGardenerState
{
    void action(Gardener gardener);
}