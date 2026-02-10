package pl.garden.patterns.state;

import pl.garden.model.Coordinates;
import pl.garden.model.Gardener;

public class ReturningState implements IGardenerState
{
    private static final Coordinates HOME_LOCATION = new Coordinates(50, 50);

    @Override
    public void action(Gardener gardener)
    {
        gardener.moveTo(HOME_LOCATION);

        if (gardener.getLocation().distanceTo(HOME_LOCATION) < 5.0)
        {
            gardener.regenerateEnergy();
            gardener.setState(new IdleState());
        }
    }
}