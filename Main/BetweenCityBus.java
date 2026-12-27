/**
 * Represents a bus that operates between cities
 * In addition to the general bus properties, it tracks ticket sales and the condition and usage of its washroom
 */

public class BetweenCityBus extends Bus
{
    private int ticketSold;
    private double ticketPrice;
    private boolean washroomUsed;
    private boolean washroomClogged;

    /**
     * Constructs a between-city bus with the specified bus information, ticket information, and washroom status
     *
     * @param fuelCapacity the maximum amount of fuel the bus can hold in Litres
     * @param currentFuelAmount the current amount of fuel in the bus in Litres
     * @param speed the speed of the bus in KM/H
     * @param seatCount the total number of seats on the bus
     * @param distanceMoved the total distance the bus has travelled in KM
     * @param serviceStartYear the year the bus entered service
     * @param id the unique identifier of the bus
     * @param ticketSold the current number of tickets sold
     * @param ticketPrice the price of each ticket in $
     * @param washroomUsed whether the washroom is currently in use
     * @param washroomClogged whether the washroom is currently clogged
     */

    public BetweenCityBus(double fuelCapacity, double currentFuelAmount, double speed, int seatCount, double distanceMoved, int serviceStartYear, String id, int ticketSold, double ticketPrice, boolean washroomUsed, boolean washroomClogged)
    {
        super(fuelCapacity, currentFuelAmount, speed, seatCount, distanceMoved, serviceStartYear, id);

        this.ticketSold = ticketSold;
        this.ticketPrice = ticketPrice;
        this.washroomUsed = washroomUsed;
        this.washroomClogged = washroomClogged;
    }

    /**
     * Returns the number of tickets currently sold
     *
     * @return the number of tickets sold
     */

    public int getTicketSold() {
        return this.ticketSold;
    }

    /**
     * Returns the price of an individual ticket
     *
     * @return the ticket price
     */

    public double getTicketPrice() {
        return this.ticketPrice;
    }

    /**
     * Sells one ticket if there are still available seats on the bus
     */

    public void buyTickets() {
        if (this.getTicketSold() < super.getSeatCount()) {
            this.ticketSold++;
        }
    }

    /**
     * Cancels one ticket if at least one ticket has been sold
     */

    public void cancelTicket() {
        if (this.getTicketSold() > 0) {
            this.ticketSold--;
        }
    }

    /**
     * Checks whether the washroom is currently in use
     *
     * @return true if the washroom is in use, or false otherwise
     */

    public boolean isWashroomUsed() {
        return this.washroomUsed;
    }

    /**
     * Marks the washroom as no longer being in use
     */

    public void openWashroom() {
        this.washroomUsed = false;
    }

    /**
     * Checks whether the washroom is currently clogged
     *
     * @return true if the washroom is clogged, or false otherwise
     */

    public boolean isWashroomClogged() {
        return this.washroomClogged;
    }

    /**
     * Reports that the washroom is clogged
     */

    public void washroomReportClogged() {
        this.washroomClogged = true;
    }

    /**
     * Marks the washroom as unclogged
     */

    public void unclogWashroom() {
        this.washroomClogged = false;
    }

    /**
     * Marks the washroom as currently being used
     */

    public void useWashRoom() {
        this.washroomUsed = true;
    }
}