public class Main {
    /**
     * Run the demo of all the methods in BusManager, Vehicle, Bus, BetweenCityBus, and InCityBus
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args)
    {
        // run demo
        busManagerDemo();
    }

    public static void busManagerDemo()
    {
        // =========================================
        // 1. CREATE BUS MANAGER
        // =========================================


        BusManager<Bus> manager = new BusManager<>();


        // =========================================
        // 2. CREATE BUSES
        // =========================================

        System.out.println("\n========== DEMONSTRATION ==========\n\n");

        InCityBus bus001 = new InCityBus(176.76, 6.7, 42.0, 45, 0.0, 2025, "bus001", false);
        System.out.println("\nCreated in city bus, " + bus001.getId() + " with the following properties:"
            + "\n Fuel Capacity: " + bus001.getFuelCap() + " Litres"
            + "\n Current Amount of Fuel: " + bus001.getCurrentFuel() + " Litres"
            + "\n Speed: " + bus001.getSpeed() + " Kilometers Per Hour"
            + "\n Seat Count: " + bus001.getSeatCount()
            + "\n Years of Service: " + bus001.getServiceStartYear()
            + "\n \n ===================================================================================== \n");

        InCityBus bus002 = new InCityBus(263.87, 108.65, 2.4, 50, 0.0, 2025, "bus002", false);
        System.out.println("Created in city bus, " + bus002.getId() + " with the following properties:"
            + "\n Fuel Capacity: " + bus002.getFuelCap() + " Litres"
            + "\n Current Amount of Fuel: " + bus002.getCurrentFuel() + " Litres"
            + "\n Speed: " + bus002.getSpeed() + " Kilometers Per Hour"
            + "\n Seat Count: " + bus002.getSeatCount()
            + "\n Years of Service: " + bus002.getServiceStartYear()
            + "\n \n ===================================================================================== \n");

        InCityBus bus003 = new InCityBus(153.98, 75.0, 1.5, 40, 0.0, 2026, "bus003", false);
        System.out.println("Created in city bus, " + bus003.getId() + " with the following properties:"
            + "\n Fuel Capacity: " + bus003.getFuelCap() + " Litres"
            + "\n Current Amount of Fuel: " + bus003.getCurrentFuel() + " Litres"
            + "\n Speed: " + bus003.getSpeed() + " Kilometers Per Hour"
            + "\n Seat Count: " + bus003.getSeatCount()
            + "\n Years of Service: " + bus003.getServiceStartYear()
            + "\n \n ===================================================================================== \n");

        BetweenCityBus bus004 = new BetweenCityBus(598.97, 0.001, 1.0, 60, 0.0, 2025, "bus004", 9, 5.0, false, true);
        System.out.println("Created between city bus, " + bus004.getId() + " with the following properties:"
            + "\n Fuel Capacity: " + bus004.getFuelCap() + " Litres"
            + "\n Current Amount of Fuel: " + bus004.getCurrentFuel() + " Litres"
            + "\n Speed: " + bus004.getSpeed() + " Kilometers Per Hour"
            + "\n Seat Count: " + bus004.getSeatCount()
            + "\n Years of Service: " + bus004.getServiceStartYear()
            + "\n Tickets Sold: " + bus004.getTicketSold()
            + "\n Ticket Price: $" + bus004.getTicketPrice()
            + "\n Washroom Used: " + bus004.isWashroomUsed()
            + "\n Washroom Clogged: " + bus004.isWashroomClogged()
            + "\n \n ===================================================================================== \n");

        BetweenCityBus bus005 = new BetweenCityBus(478.54, 190.0, 29.0, 50, 0.0, 2024, "bus005", 7, 2.0, false, false);
        System.out.println("Created between city bus, " + bus005.getId() + " with the following properties:"
            + "\n Fuel Capacity: " + bus005.getFuelCap() + " Litres"
            + "\n Current Amount of Fuel: " + bus005.getCurrentFuel() + " Litres"
            + "\n Speed: " + bus005.getSpeed() + " Kilometers Per Hour"
            + "\n Seat Count: " + bus005.getSeatCount()
            + "\n Years of Service: " + bus005.getServiceStartYear()
            + "\n Tickets Sold: " + bus005.getTicketSold()
            + "\n Ticket Price: $" + bus005.getTicketPrice()
            + "\n Washroom Used: " + bus005.isWashroomUsed()
            + "\n Washroom Clogged: " + bus005.isWashroomClogged()
            + "\n \n ===================================================================================== \n");


        // =========================================
        // 3. CREATE BUS STOPS
        // =========================================


        BusStop stop1 = new BusStop("UPEI", 3.7);
        BusStop stop2 = new BusStop("Royalty Mall", 2.8);
        BusStop stop3 = new BusStop("Charlottetown's City Hall", 3.4);
        BusStop stop4 = new BusStop("Holland College", 2.6);

        BusStop stop5 = new BusStop("Charlottetown", 45.6);
        BusStop stop6 = new BusStop("Kensington", 31.2);
        BusStop stop7 = new BusStop("Summerside", 55.7);


        // =========================================
        // 4. CREATE SPONSOR ARRAYS
        // =========================================


        bus001.addSponsor("Subway");
        bus001.addSponsor("Mcdonalds");

        bus002.addSponsor("TacoBell");
        bus002.addSponsor("Nike");
        bus002.addSponsor("Confederation Center of the Arts");

        bus003.addSponsor("Apple");

        bus004.addSponsor("UPEI");
        bus004.addSponsor("Nike");

        System.out.println(bus001.getSponsors()
        + "\n \n ========================================================================= \n");

        System.out.println(bus002.getSponsors()
        + "\n \n ========================================================================= \n");

        System.out.println(bus003.getSponsors()
        + "\n \n ========================================================================= \n");

        System.out.println(bus004.getSponsors()
        + "\n \n ========================================================================= \n");

        System.out.println(bus005.getSponsors()
        + "\n \n ========================================================================= \n");


        // =========================================
        // 5. ADD BUS STOPS TO EACH BUS
        // =========================================


        // bus001: UPEI -> City Hall -> Royalty Mall
        bus001.addBusStop(stop1);
        bus001.addBusStop(stop3);
        bus001.addBusStop(stop2);

        // bus002: Royalty Mall -> Holland College
        bus002.addBusStop(stop2);
        bus002.addBusStop(stop4);

        // bus003: Holland College -> UPEI -> City Hall -> Royalty Mall
        bus003.addBusStop(stop4);
        bus003.addBusStop(stop1);
        bus003.addBusStop(stop3);
        bus003.addBusStop(stop2);

        // bus004: Kensington -> Charlottetown
        bus004.addBusStop(stop6);
        bus004.addBusStop(stop5);

        // bus005: Charlottetown -> Kensington -> Summerside
        bus005.addBusStop(stop5);
        bus005.addBusStop(stop6);
        bus005.addBusStop(stop7);

        System.out.println("\nIn City Bus's stops map:");

        System.out.println("bus001: UPEI = 3.7km > Charlottetown's City Hall = 3.4km > Royalty Mall = 2.8km > UPEI");

        System.out.println("bus002: Royalty Mall = 2.8km > Holland College = 2.6km > Royalty Mall");

        System.out.println("bus003: Holland College = 2.6km > UPEI = 3.7km > Charlottetown's City Hall = 3.4km > Royalty Mall = 2.8 > Holland College");

        System.out.println("\nBetween City Bus's stops map:");

        System.out.println("bus004: Kensington = 31.2km > Charlottetown = 45.6km > Kensington");

        System.out.println("bus005: Charlottetown =45.6> Kensington = 31.2km > Summerside = 55.7km > Charlottetown");


        // =========================================
        // 6. THE ACTUAL MANAGEMENT SYSTEM TEST
        // =========================================


        System.out.println("\n========== BUS MANAGER TEST ==========");

        System.out.println("\nPrinting all buses before adding to Bus Manager:");

        manager.reportAll();

        manager.add(bus001);
        manager.add(bus002);
        manager.add(bus003);
        manager.add(bus004);
        manager.add(bus005);

        System.out.println("\nPrinting all buses after adding to Bus Manager:");

        manager.reportAll();

        System.out.println("\nChecking whether bus004 exists:");

        System.out.println(manager.contains(bus004));

        System.out.println("\nRemoving bus004:");

        manager.remove(bus004);

        System.out.println("\nPrinting all buses after removal:");

        manager.reportAll();

        System.out.println("\nChecking whether bus004 exists:");

        System.out.println(manager.contains(bus004));


        // =========================================
        // 7. BUS + VEHICLE DEMO
        // =========================================


        System.out.println("\n========== BUS DEMO ==========");

        // Bus initialized its current stop, basically you could think of it as move into their first stop

        //0th Movement
        bus003.move();

        System.out.println("\n" + bus003.getId() + " moved into its first stop: " + bus003.getBusStopName());

        //First Movement
        System.out.println("\n" + bus003.getId() + " is moving.");

        bus003.move();
        bus003.setCurrentFuel(bus003.getCurrentFuel() - 3);


        // Customer presses stop button
        bus003.pressStopButton();

        System.out.println("\nA customer has pressed the stop button.");

        System.out.println("Stop button status: " + bus003.getStopNextStatus());


        // Second movement
        bus003.move();
        bus003.setCurrentFuel(bus003.getCurrentFuel() - 4.1);

        System.out.println("\nThe bus is approaching its next stop.");

        System.out.println("Next stop: " + bus003.getBusStopName());

        System.out.println("Customer has reached their destination.");
        
        bus003.removeStopStatus();

        System.out.println("Stop button reset");
        
        System.out.println("Remaining fuel: " + String.format("%.2f", bus003.getCurrentFuel()) + " Litres left.");


        // Third movement
        bus003.move();
        bus003.setCurrentFuel(bus003.getCurrentFuel() - 1.4);


        // Fourth movement
        bus003.move();
        bus003.setCurrentFuel(bus003.getCurrentFuel() - 2.3);


        // Customer asks for distance to Holland College
        System.out.println("\nA customer asks how much further until Holland College.");

        System.out.println("Distance remaining: " + bus003.getDistanceLeftToStop("Holland College") + " Kilometers.");


        // Fifth movement
        bus003.move();
        bus003.setCurrentFuel(bus003.getCurrentFuel() - 3.3);

        System.out.println("\nNext stop: " + bus003.getBusStopName());

        System.out.println("Remaining fuel: " + String.format("%.2f", bus003.getCurrentFuel()) + " Litres left.");


        // Sixth movement
        bus003.move();
        bus003.setCurrentFuel(bus003.getCurrentFuel() - 2.5);


        // Customer asks how far the bus travelled
        System.out.println("\nA customer asks how far the bus has travelled since the last stop.");

        System.out.println("Distance travelled: " + bus003.getDistanceMoved() + " Kilometers.");


        // Seventh movement
        bus003.move();
        bus003.setCurrentFuel(bus003.getCurrentFuel() - 4.1);

        // Eighth movement
        bus003.move();
        bus003.setCurrentFuel(bus003.getCurrentFuel() - 6.7);

        System.out.println("\nNext stop: " + bus003.getBusStopName());

        System.out.println("Remaining fuel: " + String.format("%.2f", bus003.getCurrentFuel()) + " Litres left.");


        // Ninth movement
        bus003.move();
        bus003.setCurrentFuel(bus003.getCurrentFuel() - 1.6);


        // Customer presses stop button
        bus003.pressStopButton();

        System.out.println("\nA customer has pressed the stop button.");

        System.out.println("Stop button status: " + bus003.getStopNextStatus());


        // Tenth movement
        bus003.move();
        bus003.setCurrentFuel(bus003.getCurrentFuel() - 6.8);

        System.out.println("\nNext stop: " + bus003.getBusStopName());

        System.out.println("Customer has reached their destination.");

        System.out.println("Stop button reset");

        bus003.removeStopStatus();

        System.out.println("Remaining fuel: " + String.format("%.2f", bus003.getCurrentFuel()) + " Litres left.");


        // =========================================
        // 8. BETWEEN CITY BUS DEMO
        // =========================================


        // =========================================
        // 9. TICKET SYSTEM
        // =========================================

        System.out.println("\n========== BETWEEN CITY BUS DEMO ==========");

        System.out.println("\n========== TICKET SYSTEM ==========");

        System.out.println("\nTicket price: $" + bus005.getTicketPrice());

        System.out.println("Total tickets sold: " + bus005.getTicketSold());

        // Buy 5 tickets
        System.out.println("\nFive customers purchase tickets.");

        for (int i = 0; i < 5; i++) {
            bus005.buyTickets();
        }

        System.out.println("Total tickets sold: " + bus005.getTicketSold());


        // Cancel 4 tickets
        System.out.println("\nFour customers cancel their tickets.");

        for (int i = 0; i < 4; i++) {
            bus005.cancelTicket();
        }

        System.out.println("Total tickets sold: " + bus005.getTicketSold());


        // =========================================
        // 10. MOVING + WASHROOM DEMO
        // =========================================

        System.out.println("\n========== BETWEEN CITY BUS MOVING DEMO ==========");

        // Bus initialized its current stop, basically you could think of it as move into their first stop

        //0th Movement
        bus005.move();

        System.out.println("\n" + bus005.getId() + " moved into its first stop: " + bus005.getBusStopName());

        // First movement
        System.out.println("\n" + bus005.getId() + " starts moving.");

        bus005.move();
        bus005.setCurrentFuel(bus005.getCurrentFuel() - 25);

        System.out.println("Is washroom in use: " + bus005.isWashroomUsed());

        System.out.println("Is washroom clogged: " + bus005.isWashroomClogged());

        // Customer uses washroom
        System.out.println("\nA customer uses the washroom.");

        bus005.useWashRoom();

        System.out.println("Is washroom in use: " + bus005.isWashroomUsed());

        System.out.println("Is washroom clogged: " + bus005.isWashroomClogged());

         // Customer asks distance to Summerside
        System.out.println("\nA customer asks how much further until Summerside.");

        System.out.println("Distance remaining: " + bus005.getDistanceLeftToStop("Summerside") + " Kilometers");

        // Open washroom
        System.out.println("\nThe customer finishes using the washroom.");

        bus005.openWashroom();

        System.out.println("Is washroom in use: " + bus005.isWashroomUsed());

        System.out.println("Is washroom clogged: " + bus005.isWashroomClogged());

        // Second movement
        bus005.move();
        bus005.setCurrentFuel(bus005.getCurrentFuel() - 16);

        System.out.println("\nNext stop: " + bus005.getBusStopName());

        System.out.println("Remaining fuel: " + bus005.getCurrentFuel() + " Liters left");

        // Third movement
        bus005.move();
        bus005.setCurrentFuel(bus005.getCurrentFuel() - 21);

        // Fourth movement
        bus005.move();
        bus005.setCurrentFuel(bus005.getCurrentFuel() - 20);

        System.out.println("\nNext stop: " + bus005.getBusStopName());

        System.out.println("Remaining fuel: " + bus005.getCurrentFuel() + " Liters left");


        // Customer reaches Summerside
        System.out.println("\nThe bus has reached Summerside.");

        System.out.println("\nUpon leaving, the customer confessed that they had left the washroom in an undesirable state due to their recent craving of Dorito (spicy edition).");

        bus005.washroomReportClogged();

        System.out.println("Is washroom clogged: " + bus005.isWashroomClogged());

        // Fifth movement
        bus005.move();
        bus005.setCurrentFuel(bus005.getCurrentFuel() - 14);

        // Sixth movement
        bus005.move();
        bus005.setCurrentFuel(bus005.getCurrentFuel() - 13);

        System.out.println("\nNext stop: " + bus005.getBusStopName());

        System.out.println("Remaining fuel: " + bus005.getCurrentFuel() + " Liters left");

        // =========================================
        // 11. UNCLOG WASHROOM
        // =========================================

        System.out.println("\nThe bus driver called upon 50 plumbers "
                + "to sort out that ordeal. The smell of rotten "
                + "and acidified spicy Dorito filled the bus with "
                + "a nauseating stench that will leave one with "
                + "PTSD for life after 5 rounds of vomiting, "
                + "28 trips to the hospital, and a nose that will "
                + "never forget that putrid overflowing washroom.");

        System.out.println("\n50 plumbers are able to unclog "
                + "the washroom after 2 years of continuous "
                + "dedicated work.");

        bus005.unclogWashroom();

        System.out.println("Washroom currently used: "
                + bus005.isWashroomUsed());

        System.out.println("Washroom clogged: "
                + bus005.isWashroomClogged());


        // =========================================
        // END OF DEMONSTRATION
        // =========================================

        System.out.println("\n========== END OF BUS DEMONSTRATION ==========");
    }
}
