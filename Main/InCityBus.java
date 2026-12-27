/**
 * Represents a bus that operates in a city
 * Tracks whether a passenger has requested the bus to stop
 */

public class InCityBus extends Bus
{
    private boolean stopForNextStop;

    /**
     * Constructs an in-city bus with the specified bus information and next-stop request status
     *
     * @param fuelCapacity the maximum amount of fuel the bus can hold in Litres
     * @param currentFuelAmount the current amount of fuel in the bus in Litres
     * @param speed the speed of the bus in KM/H
     * @param seatCount the total number of seats on the bus
     * @param distanceMoved the total distance the bus has travelled in KM
     * @param serviceStartYear the year the bus entered service
     * @param id the unique identifier of the bus
     * @param stopForNextStop whether a passenger has requested the next stop
     */

    public InCityBus(double fuelCapacity, double currentFuelAmount, double speed, int seatCount, double distanceMoved, int serviceStartYear, String id, boolean stopForNextStop)
    {
        super(fuelCapacity, currentFuelAmount, speed, seatCount, distanceMoved, serviceStartYear, id);

        this.stopForNextStop = stopForNextStop;
    }

    /**
     * Returns the current next-stop request status
     *
     * @return true if a stop has been requested, or false otherwise
     */

    public boolean getStopNextStatus() {
        return this.stopForNextStop;
    }

    /**
     * Activates the next-stop request
     */

    public void pressStopButton() {
        this.stopForNextStop = true;
    }

    /**
     * Removes the current next-stop request
     */

    public void removeStopStatus() {
        this.stopForNextStop = false;
    }
}