package pl.garden.model;

public class Coordinates
{
    private final double x;
    private final double y;

    public Coordinates(double x, double y)
    {
        this.x = x;
        this.y = y;
    }

    public double getX()
    {
        return x;
    }

    public double getY()
    {
        return y;
    }

    public double distanceTo(Coordinates other)
    {
        return Math.sqrt(Math.pow(this.x - other.x, 2) + Math.pow(this.y - other.y, 2));
    }

    @Override
    public String toString()
    {
        return String.format("[%.1f, %.1f]", x, y);
    }
}