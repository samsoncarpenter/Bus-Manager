/**
 * Represents a bus stop with a name and the distance from the current stop to the next stop.
 */

public class BusStop {
    private String name;
    private double distanceFromNextStop;

    /**
     * Constructs a bus stop with the specified name and distance to the next stop
     *
     * @param name the name of the bus stop
     * @param distanceFromNextStop the distance from this stop to the next stop
     */

    public BusStop(String name, double distanceFromNextStop) {
        this.name = name;
        this.distanceFromNextStop = distanceFromNextStop;
    }

    /**
     * Returns the name of the bus stop
     *
     * @return the name of the bus stop
     */

    public String getName() {
        return this.name;
    }

    /**
     * Returns the distance from this bus stop to the next stop
     *
     * @return the distance to the next bus stop
     */

    public double getDistanceFromNextStop() {
        return this.distanceFromNextStop;
    }
}