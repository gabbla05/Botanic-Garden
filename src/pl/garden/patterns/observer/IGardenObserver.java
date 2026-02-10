package pl.garden.patterns.observer;

import pl.garden.model.Plant;

public interface IGardenObserver
{
    void onPlantStatusChange(Plant plant);
}