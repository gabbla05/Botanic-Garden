package pl.garden.patterns.state;

import pl.garden.model.Gardener;

public class IdleState implements IGardenerState
{
    @Override
    public void action(Gardener gardener)
    {
        if (gardener.getEnergy() < 100)
        {
            gardener.decreaseEnergy(-0.5);
        }
    }
}