package pl.garden.patterns.state;

import pl.garden.model.Gardener;
import pl.garden.model.Plant;
import pl.garden.patterns.plantstate.HealthyState; // Import

public class WorkingState implements IGardenerState
{
    @Override
    public void action(Gardener gardener)
    {
        gardener.decreaseEnergy(0.1);

        if (gardener.getTargetPlant() != null)
        {
            gardener.getTargetPlant().performCare();

            if (gardener.getTargetPlant().getState() instanceof HealthyState)
            {
                gardener.setTargetPlant(null);

                if (gardener.getEnergy() > 20.0)
                {
                    Plant nextPlant = gardener.getManager().findTaskNearby(gardener);
                    if (nextPlant != null)
                    {
                        gardener.setTargetPlant(nextPlant);
                        gardener.setState(new TravelingState());
                        return;
                    }
                }
                gardener.setState(new ReturningState());
            }
        }
        else
        {
            gardener.setState(new ReturningState());
        }
    }
}