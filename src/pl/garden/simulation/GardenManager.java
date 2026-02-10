package pl.garden.simulation;

import pl.garden.model.*;
import pl.garden.patterns.observer.IGardenObserver;
import pl.garden.patterns.plantstate.DeadState;
import pl.garden.patterns.plantstate.HealthyState;
import pl.garden.patterns.state.IdleState;
import pl.garden.patterns.state.ReturningState;
import pl.garden.patterns.state.TravelingState;
import pl.garden.patterns.strategy.ClosestHealthyGardenerStrategy;
import pl.garden.patterns.strategy.ITaskAssignmentStrategy;
import pl.garden.patterns.weather.IWeatherState;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class GardenManager implements IGardenObserver
{
    private List<Plant> plants = new ArrayList<>();
    private List<Gardener> gardeners = new ArrayList<>();
    private List<Coordinates> treeLocations = new ArrayList<>();
    private WeatherManager weatherManager = new WeatherManager();
    private ITaskAssignmentStrategy strategy = new ClosestHealthyGardenerStrategy();
    private Random random = new Random();

    private final Coordinates HOUSE_CENTER = new Coordinates(64, 64);

    private final double MIN_DIST_FROM_HOUSE = 250.0;
    private final double MIN_DIST_BETWEEN_TREES = 180.0;
    private final double MIN_DIST_BETWEEN_PLANTS = 100.0;
    private final double MIN_DIST_PLANT_TO_TREE = 110.0;

    public void initialize()
    {
        generateTrees(3);
        generatePlants(12);
        gardeners.add(new Gardener("Janusz", new Coordinates(60, 60), this));
        gardeners.add(new Gardener("Grażyna", new Coordinates(60, 60), this));
        gardeners.add(new Gardener("Wiesiek", new Coordinates(60, 60), this));
    }

    public void tick()
    {
        weatherManager.update();
        IWeatherState currentWx = weatherManager.getCurrentState();

        for (Plant p : plants) p.growTick(currentWx);
        for (Gardener g : gardeners) g.update(currentWx);

        dispatchTasks();
    }

    private void dispatchTasks()
    {
        List<Plant> problems = plants.stream()
                .filter(p -> p.getState().needsHelp())
                .filter(p -> !isTargeted(p))
                .sorted(Comparator.comparingDouble(Plant::getHydrationLevel))
                .collect(Collectors.toList());

        List<Gardener> available = gardeners.stream()
                .filter(g -> (g.getState() instanceof IdleState || g.getState() instanceof ReturningState))
                .filter(g -> g.getEnergy() > 20.0)
                .collect(Collectors.toList());

        for (Plant plant : problems)
        {
            if (available.isEmpty()) break;
            Gardener best = strategy.findGardener(plant, available);
            if (best != null)
            {
                best.setTargetPlant(plant);
                best.setState(new TravelingState());
                available.remove(best);
            }
        }
    }

    public boolean isTargeted(Plant p)
    {
        return gardeners.stream().anyMatch(g -> g.getTargetPlant() == p);
    }

    public Plant findTaskNearby(Gardener gardener)
    {
        double searchRange = 1000.0;
        return plants.stream()
                .filter(p -> p.getState().needsHelp()) // Polimorfizm!
                .filter(p -> p.getLocation().distanceTo(gardener.getLocation()) < searchRange)
                .filter(p -> !isTargeted(p))
                .min(Comparator.comparingDouble(p -> p.getLocation().distanceTo(gardener.getLocation())))
                .orElse(null);
    }

    private void generatePlants(int count)
    {
        int attempts = 0;
        while (plants.size() < count && attempts < 2000)
        {
            attempts++;
            double rx = 80 + random.nextDouble() * 650;
            double ry = 80 + random.nextDouble() * 450;
            Coordinates c = new Coordinates(rx, ry);
            boolean safeFromHouse = c.distanceTo(HOUSE_CENTER) > MIN_DIST_FROM_HOUSE;
            boolean safeFromTrees = isFarFromList(c, treeLocations, MIN_DIST_PLANT_TO_TREE);
            boolean safeFromPlants = true;
            for(Plant p : plants)
            {
                if (p.getLocation().distanceTo(c) < MIN_DIST_BETWEEN_PLANTS) safeFromPlants = false;
            }

            if (safeFromHouse && safeFromTrees && safeFromPlants)
            {
                Plant p = PlantFactory.createRandomPlant(c);
                p.addObserver(this);
                plants.add(p);
            }
        }
    }

    private void generateTrees(int count)
    {
        int attempts = 0;
        while (treeLocations.size() < count && attempts < 1000)
        {
            attempts++;
            double rx = 80 + random.nextDouble() * 650;
            double ry = 120 + random.nextDouble() * 400;
            Coordinates c = new Coordinates(rx, ry);
            if (c.distanceTo(HOUSE_CENTER) > MIN_DIST_FROM_HOUSE && isFarFromList(c, treeLocations, MIN_DIST_BETWEEN_TREES))
            {
                treeLocations.add(c);
            }
        }
    }

    private boolean isFarFromList(Coordinates p, List<Coordinates> list, double minDistance)
    {
        for (Coordinates existing : list) if (p.distanceTo(existing) < minDistance) return false;
        return true;
    }

    @Override
    public void onPlantStatusChange(Plant plant) {}

    public List<Plant> getPlants()
    {
        return plants;
    }

    public List<Gardener> getGardeners()
    {
        return gardeners;
    }

    public List<Coordinates> getTreeLocations()
    {
        return treeLocations;
    }

    public WeatherManager getWeatherManager()
    {
        return weatherManager;
    }
}