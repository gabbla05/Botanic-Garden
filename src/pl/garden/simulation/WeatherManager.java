package pl.garden.simulation;

import pl.garden.patterns.weather.*;
import java.util.Random;

public class WeatherManager {

    private IWeatherState currentState = new SunnyState();
    private int weatherTimer = 0;
    private final Random random = new Random();

    public void update()
    {
        weatherTimer++;
        if (weatherTimer > 500)
        {
            weatherTimer = 0;
            changeWeather();
        }
    }

    private void changeWeather()
    {
        double roll = random.nextDouble();

        if (roll < 0.6) currentState = new SunnyState();
        else if (roll < 0.9) currentState = new RainyState();
        else currentState = new StormState();
    }

    public IWeatherState getCurrentState()
    {
        return currentState;
    }
}