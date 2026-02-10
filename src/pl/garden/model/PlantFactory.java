package pl.garden.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Function;

public class PlantFactory {
    private static final Random random = new Random();
    private static final List<Function<Coordinates, Plant>> constructors = new ArrayList<>();

    static
    {
        constructors.add(Tulip::new);
        constructors.add(Daisy::new);
        constructors.add(Lily::new);
    }

    public static Plant createRandomPlant(Coordinates location)
    {
        int index = random.nextInt(constructors.size());

        Plant plant = constructors.get(index).apply(location);

        plant.setInitialHydration(10.0 + random.nextDouble() * 90.0);
        return plant;
    }
}