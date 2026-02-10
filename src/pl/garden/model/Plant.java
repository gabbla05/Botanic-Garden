package pl.garden.model;

import pl.garden.patterns.observer.IGardenObserver;
import pl.garden.patterns.plantstate.*;
import pl.garden.patterns.weather.IWeatherState;
import java.util.ArrayList;
import java.util.List;

public abstract class Plant
{
    protected Coordinates location;
    protected IPlantState state;
    protected double hydrationLevel = 100.0;

    private List<IGardenObserver> observers = new ArrayList<>();

    public Plant(Coordinates location)
    {
        this.location = location;
        this.state = new HealthyState();
    }

    public void setInitialHydration(double level)
    {
        this.hydrationLevel = level;
        if (this.hydrationLevel < 30) this.state = new ThirstyState();
        else this.state = new HealthyState();
    }

    public void growTick(IWeatherState weather)
    {
        if (state instanceof DeadState) return;

        weather.affectPlant(this);

        state.handleTick(this);
    }

    public void performCare()
    {
        this.hydrationLevel = 100.0;
        this.state = new HealthyState();
    }

    public void changeHydration(double amount)
    {
        this.hydrationLevel += amount;
        if (this.hydrationLevel > 100.0) this.hydrationLevel = 100.0;
        if (this.hydrationLevel < 0.0) this.hydrationLevel = 0.0;
    }

    public void setState(IPlantState newState)
    {
        this.state = newState;
        notifyObservers();
    }

    public void setHydrationLevel(double v)
    {
        this.hydrationLevel = v;
    }

    public void addObserver(IGardenObserver observer)
    {
        observers.add(observer);
    }

    public void notifyObservers()
    {
        for (IGardenObserver o : observers) o.onPlantStatusChange(this);
    }

    public double getHydrationLevel()
    {
        return hydrationLevel;
    }

    public Coordinates getLocation()
    {
        return location;
    }

    public IPlantState getState()
    {
        return state;
    }
}