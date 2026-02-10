package pl.garden.patterns.state;

import pl.garden.model.Gardener;

public class TravelingState implements IGardenerState
{
    @Override
    public void action(Gardener gardener)
    {
        if (gardener.getTargetPlant() == null)
        {
            gardener.setState(new IdleState());
            return;
        }

        gardener.decreaseEnergy(0.02);
        gardener.moveTo(gardener.getTargetPlant().getLocation());

        double dist = gardener.getLocation().distanceTo(gardener.getTargetPlant().getLocation());
        if (dist < 5.0)
        {
            gardener.setState(new WorkingState());
        }
    }
}