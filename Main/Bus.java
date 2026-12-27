import java.util.ArrayList;

/**
 * Represents an abstract bus that extends the Vehicle class
 * A bus maintains a collection of sponsors, a linked list of bus stops and tracks its current bus stop while moving along its route
 */

public abstract class Bus extends Vehicle{
    private String id;
    private ArrayList<String> sponsors;
    private Node<BusStop> busStopHead;
    private Node<BusStop> currentBusStop;

    /**
     * Constructs a Bus with the specified vehicle properties and unique ID
     * Initializes an empty sponsor list and an empty bus stop linked list
     *
     * @param fuelCapacity the maximum fuel capacity of the bus in Litres
     * @param currentFuelAmount the current amount of fuel in the bus in Litres
     * @param speed the speed of the bus in KM/H
     * @param seatCount the number of seats available on the bus
     * @param distanceMoved the distance the bus has moved since its last stop in KM
     * @param serviceStartYear the year the bus began service
     * @param id the unique identifier of the bus
     */

    public Bus(double fuelCapacity, double currentFuelAmount, double speed, int seatCount, double distanceMoved, int serviceStartYear, String id) {

        super(fuelCapacity, currentFuelAmount, speed, seatCount, distanceMoved, serviceStartYear);

        this.id = id;
        this.sponsors = new ArrayList<String>();
        this.busStopHead = null;
    }

    /**
     * Returns the unique identifier of the bus
     *
     * @return the bus ID
     */

    public String getId() {
        return this.id;
    }

    private Node<BusStop> wrapToHeadBusStop(Node<BusStop> busStopNode) // for internal use only
    {
        if(busStopNode == null)
        {
            return this.busStopHead;
        }

        return busStopNode;
    }

    private double getDistanceLeftToStopCalculation(String targetStopName, Node<BusStop> busStopNode)
    {
        /*
            expected behavivour:
            let say if you have 3 stop: 1 => 2 => 3 => 4, 1 => 2 have a distance of 100, 2 => 3 have a distance of 150, 3 => 4 have a distance of 200, and 4 => 1 have a distance of 250

            here is all the cases that could happen:

            1. user is between 1 and 2 (last stop is 1), they moved 50 from 1, they check how much further it is to 2 => 100 - 50 = 50
            2. user is between 1 and 2 (last stop is 1), they moved 50 from 1, they check how much further it is to 4 => (100 - 50) + 150 + 200 = 400
            3. user is between 1 and 2 (last stop is 1), they moved 50 from 1, they check how much further it is to 5 => Invalid
            4. user is between 1 and 2 (last stop is 1), they moved 50 from 1, they check how much further it is to go back to 1 => (100 - 50) + 150 + 200 + 250 = 650
        */

        BusStop nextStop = wrapToHeadBusStop(busStopNode.nextNode()).getItem();
        BusStop currentBusStop = this.currentBusStop.getItem();
        BusStop busStop = busStopNode.getItem();

        if(targetStopName.equals(nextStop.getName()) && busStop.equals(currentBusStop)) // case 1 => if the target have the same name as the next stop and recursive bus stop is the current stop
        {
            return currentBusStop.getDistanceFromNextStop() - super.getDistanceMoved();
        }
        else
        {
            // only run 1 time, no matter if the bus stop's chain is longer
            if(targetStopName.equals(nextStop.getName())) // case 2's base case (recursion last layer): if target is next stop
            {
                return busStop.getDistanceFromNextStop(); // give distance for 3 => 4, so 200
            }

            if(nextStop.equals(currentBusStop)) // case 3:
            {
                /*
                    here is how it worked:
                    user is between 1 and 2, moved 50 from 1
                    1 => 2: 50
                    2 => 3: 150
                    3 => 1: 200
                    1 => 2: wait a minute, i added that

                    => if the user wanted to go to 1 or 2 or 3, then they already leave above
                    => anymore calculation is wasted, since the user could just left early
                    
                    so the recursion continued since equals() check was failing each time, leading to infinite recursion if the repeated 1 => 2 wasn't checked
                */
                throw new IllegalArgumentException("this stop doesn't exist for " + this.getId() + ": " + targetStopName);
            }

            // only run 1 time, no matter if the bus stop's chain is longer
            if(busStop.equals(currentBusStop)) // case 2's 1st recursion layer: if recursive bus stop is the current stop
            {
                return currentBusStop.getDistanceFromNextStop() - super.getDistanceMoved() + getDistanceLeftToStopCalculation(targetStopName, wrapToHeadBusStop(busStopNode.nextNode())); // give distance 1 => 2, moved 50, so 100 - 50
            }
            
            // case 2's middle recursion layer
            return busStop.getDistanceFromNextStop() + getDistanceLeftToStopCalculation(targetStopName, wrapToHeadBusStop(busStopNode.nextNode())); // give distance for 2 => 3, so 150
            // if there was more stops, so: 1 => 2 => 3 => 4 => 5 => 6 => 7, this will covered for 2 => 3, 3 => 4, 4 => 5, and 5 => 6
        }
    }

     /**
     * Calculates the remaining distance from the current bus position to a specified bus stop
     *
     * @param targetStopName the name of the destination bus stop
     * @return the remaining distance to the specified stop
     * @throws IllegalArgumentException if the specified stop does not exist
     */

    public double getDistanceLeftToStop(String targetStopName) // so the user could just called the name and not have to send in the Node in the parameter
    {
        if(targetStopName == null)
        {
            throw new NullPointerException("targetStopName can't be null"); // incase the user put in null for some reason
        }

        if(this.currentBusStop != null)
        {
            return this.getDistanceLeftToStopCalculation(targetStopName, this.currentBusStop);
        }

        throw new IllegalStateException("there is no stop assigned to this bus, add at least 2 stop and try again");
    }

    /**
     * Returns the names of all sponsors associated with the bus
     *
     * @return a formatted string containing the bus's sponsors or no sponsors
     */

    public String getSponsors() {
        String result = this.getId() + " is sponsored by ";

        if (this.sponsors.size() < 1) {
            result = (this.getId() + " does not have any sponsors");
            return result;
        }

        for(int i = 0; i < this.sponsors.size(); i++)
        {
            if(i == this.sponsors.size() - 1)
            {
                result += this.sponsors.get(i) + ".";
            }
            else if (i == this.sponsors.size() - 2) {
                result += this.sponsors.get(i) + " and ";
            }
            else
            {
                result += this.sponsors.get(i) + ", ";
            }
        }

        return result;
    }

    /**
     * Returns the name of the bus's current bus stop
     *
     * @return the name of the current bus stop
     */

    public String getBusStopName() {
        if(this.currentBusStop != null) // just make sure that it is not null
        {
            return this.currentBusStop.getItem().getName();
        }

        throw new IllegalStateException("No stop added, pls add at least 1 stop");
    }

    /**
     * Moves the bus forward according to its speed
     * If the bus has not yet been assigned a current stop, initializes the current stop to the head of the bus stop list
     * When the bus reaches the next stop, advances to that stop and resets the distance moved.
     */

    public void move()
    {
        if(this.currentBusStop == null) // if current is not initialized 
        {
            if(this.busStopHead != null)  // if current is initialized, so not null
            {
                this.currentBusStop = this.busStopHead;
            }
        }
        else
        {
            super.move(); // distanceMove inscrease by how much speed is

            if(super.getDistanceMoved() >= this.currentBusStop.getItem().getDistanceFromNextStop()) // is the distance that the bus moved is equal/higher than the distance from last stop to next stop
            {
                super.resetDistanceMoved(this.currentBusStop.getItem().getDistanceFromNextStop()); // reset the distanceMoved

                if(this.currentBusStop.nextNode() == null) // if the current is the tail
                {
                    this.currentBusStop = this.busStopHead; // then loop back to the head
                }
                else // go to the next one
                {
                    this.currentBusStop = this.currentBusStop.nextNode();
                }
            }
        }
    }

     /**
     * Adds a new bus stop to the end of the bus's route
     *
     * @param newStop the bus stop to add
     */

    public void addBusStop(BusStop newStop)
    {
        if(this.busStopHead == null) {
            this.busStopHead = new Node<BusStop>(newStop);
        }else {
            this.busStopHead.getTail().newNext(new Node<BusStop>(newStop));
        }
    }

     /**
     * Adds a sponsor to the bus's sponsor list
     *
     * @param sponsorText the name and/or description of the sponsor to add
     */

    public void addSponsor(String sponsorText)
    {
        this.sponsors.add(sponsorText);
    }
}