/**
 * Constructs a Vehicle with its basic information.
 *
 * @param fuelCapacity the maximum fuel capacity of the vehicle
 * @param currentFuelAmount the current amount of fuel
 * @param speed the speed of the vehicle
 * @param seatCount the number of seats in the vehicle
 * @param distanceMoved the total distance traveled
 * @param serviceStartYear the year the vehicle started service
 */

abstract class Vehicle{
    
    // states: fuelCapacity store the max currentFuelAmount can reach. currentFuelAmount track the current fuel amount. speed is the amount of distance the Vehicle move each time move() is called. distanceMoved track the amount the distance moved (since last stop for Bus and its subclass). seatCount is the amount of seat the Vehicle have, use within Bus and its subclass to track how much empty seat is left. serviceStartYear store when the Vehicle start to get use (ex: 2015, 2017, ...)
    private double fuelCapacity, currentFuelAmount, speed, distanceMoved;
    private int seatCount, serviceStartYear;

public Vehicle(double fuelCapacity, double currentFuelAmount,
                   double speed, int seatCount, double distanceMoved,
                   int serviceStartYear) {

    this.fuelCapacity = fuelCapacity;
    this.currentFuelAmount = currentFuelAmount;
    this.speed = speed;
    this.seatCount = seatCount;
    this.distanceMoved = distanceMoved;
    this.serviceStartYear = serviceStartYear;}

    public double getFuelCap(){ // give fuelCapacity, ex: 123.456
        return this.fuelCapacity;
    }
                    
    public double getCurrentFuel(){ // give currentFuelAmount, ex: 12.34
        return this.currentFuelAmount;
    }

    public double getSpeed() {
        return this.speed;
    }

    public void move(){ // distanceMoved increase by speed, ex: distanceMoved is 10, speed is 5, so distanceMoved is now 15
        this.distanceMoved += speed;
    }

    public double getDistanceMoved(){ // give distanceMoved, ex: 12.5
        return this.distanceMoved;
    }

    public int getSeatCount(){ // give seatCount, ex: 67
        return this.seatCount;
    }

    public int getServiceStartYear(){ // give serviceStartYear, ex: 2026, 2067, 2069, ...
        return this.serviceStartYear;
    }
                    
    public void setCurrentFuel(double currentFuelAmount){ // give currentFuelAmount, ex: 12.34
        this.currentFuelAmount = currentFuelAmount;
    }

    public void resetDistanceMoved(){ // reset distanceMoved. ex: 11339139913930923923993209 => 0
        this.distanceMoved = 0;
    }

    public void resetDistanceMoved(double maxDistance){ // if a maxDistance is passed in, then still give back some small distance that the Vehicle move over. ex: max is 100, moved 105 => 5
        this.distanceMoved = this.distanceMoved - maxDistance;
    }
}
