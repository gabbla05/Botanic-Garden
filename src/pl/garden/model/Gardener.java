package pl.garden.model;

import pl.garden.patterns.state.IGardenerState;
import pl.garden.patterns.state.IdleState;
import pl.garden.patterns.weather.IWeatherState;
import pl.garden.patterns.weather.SunnyState;
import pl.garden.simulation.GardenManager;

public class Gardener
{
    private String name;
    private Coordinates location;
    private double energy = 100.0;
    private IGardenerState state;
    private Plant targetPlant;
    private final GardenManager manager;

    private IWeatherState currentWeather = new SunnyState();

    public Gardener(String name, Coordinates startLocation, GardenManager manager)
    {
        this.name = name;
        this.location = startLocation;
        this.manager = manager;
        this.state = new IdleState();
    }

    public void update(IWeatherState weather)
    {
        this.currentWeather = weather;
        state.action(this);
    }

    public void update()
    {
        state.action(this);
    }

    public void setState(IGardenerState newState)
    {
        this.state = newState;
    }

    public IGardenerState getState()
    {
        return state;
    }

    public void decreaseEnergy(double amount)
    {
        this.energy -= amount;
        if (this.energy < 0) this.energy = 0;
    }

    public void regenerateEnergy()
    {
        this.energy += 1.0;
        if (this.energy > 100.0) this.energy = 100.0;
    }

    public void moveTo(Coordinates target)
    {
        double dx = target.getX() - location.getX();
        double dy = target.getY() - location.getY();
        double dist = Math.sqrt(dx*dx + dy*dy);

        double speed = currentWeather.getGardenerSpeedModifier();

        if (dist > speed)
        {
            location = new Coordinates(
                    location.getX() + (dx/dist)*speed,
                    location.getY() + (dy/dist)*speed
            );
        }
        else
        {
            location = target;
        }
    }

    public Coordinates getLocation()
    {
        return location;
    }

    public double getEnergy()
    {
        return energy;
    }

    public void setTargetPlant(Plant p)
    {
        this.targetPlant = p;
    }

    public Plant getTargetPlant()
    {
        return targetPlant;
    }

    public GardenManager getManager()
    {
        return manager;
    }

    @Override
    public String toString()
    {
        return name;
    }
}