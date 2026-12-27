/** JUnit 5 test suite for the bus project. */
public class MainTest {

    /** Creates a bus manager. */
    @Test
    public void testConstructor() {
        BusManager<Bus> manager = new BusManager<>();
        assertNotNull(manager);
    }

    /** Registers an in-city bus. */
    @Test
    public void testAddInCityBus() {
        BusManager<Bus> manager = new BusManager<>();

        InCityBus bus = new InCityBus(
            100.0, 80.0, 0.0, 40, 0.0, 2025, "IC001", false
        );

        assertFalse(manager.contains(bus));

        manager.add(bus);

        assertTrue(manager.contains(bus));
    }

    /** Registers a between-city bus. */
    @Test
    public void testAddBetweenCityBus() {
        BusManager<Bus> manager = new BusManager<>();

        BetweenCityBus bus = new BetweenCityBus(
            200.0, 150.0, 0.0, 50, 0.0, 2025, "BC001", 0, 25.0, false, false
        );

        assertFalse(manager.contains(bus));

        manager.add(bus);

        assertTrue(manager.contains(bus));
    }

    /** Registers multiple buses. */
    @Test
    public void testMultipleBuses() {
        BusManager<Bus> manager = new BusManager<>();

        InCityBus bus1 = new InCityBus(
            100.0, 80.0, 0.0, 40, 0.0, 2025, "IC001", false
        );
        InCityBus bus2 = new InCityBus(
            100.0, 90.0, 0.0, 40, 0.0, 2025, "IC002", false
        );

        manager.add(bus1);
        manager.add(bus2);

        assertTrue(manager.contains(bus1));
        assertTrue(manager.contains(bus2));
    }

    /** Removes a registered bus. */
    @Test
    public void testRemove() {
        BusManager<Bus> manager = new BusManager<>();

        InCityBus bus = new InCityBus(
            100.0, 80.0, 0.0, 40, 0.0, 2025, "IC001", false
        );

        manager.add(bus);

        assertTrue(manager.contains(bus));

        manager.remove(bus);

        assertFalse(manager.contains(bus));
    }

    /** Removes an unregistered bus without affecting existing registrations. */
    @Test
    public void testRemoveNonexistentBus() {
        BusManager<Bus> manager = new BusManager<>();

        InCityBus bus1 = new InCityBus(
            100.0, 80.0, 0.0, 40, 0.0, 2025, "IC001", false
        );

        InCityBus bus2 = new InCityBus(
            100.0, 90.0, 0.0, 40, 0.0, 2025, "IC002", false
        );

        manager.add(bus1);

        manager.remove(bus2);

        assertTrue(manager.contains(bus1));
        assertFalse(manager.contains(bus2));
    }

    /** Checks the empty in-city report. */
    @Test
    public void testReportEmptyInCityBus() {
        BusManager<Bus> manager = new BusManager<>();

        assertEquals(
            "You have no in city busses registered",
            manager.reportInCityBus()
        );
    }

    /** Checks the empty between-city report. */
    @Test
    public void testReportEmptyBetweenCityBus() {
        BusManager<Bus> manager = new BusManager<>();

        assertEquals(
            "You have no between city busses registered",
            manager.reportBetweenCityBus()
        );
    }

    /** Checks the registered in-city bus ID in the report. */
    @Test
    public void testReportInCityBus() {
        BusManager<Bus> manager = new BusManager<>();

        InCityBus bus = new InCityBus(
            100.0, 80.0, 0.0, 40, 0.0, 2025, "IC001", false
        );

        manager.add(bus);

        assertTrue(manager.reportInCityBus().contains("IC001"));
    }

    /** Checks the registered between-city bus ID in the report. */
    @Test
    public void testReportBetweenCityBus() {
        BusManager<Bus> manager = new BusManager<>();

        BetweenCityBus bus = new BetweenCityBus(
            200.0, 150.0, 0.0, 50, 0.0, 2025, "BC001", 0, 25.0, false, false
        );

        manager.add(bus);

        assertTrue(manager.reportBetweenCityBus().contains("BC001"));
    }

    /** Exercises the in-city stop-button sequence. */
    @Test
    public void testInCityBus() {
        InCityBus bus001 = new InCityBus(123.45, 100.5, 5, 30, 0, 2015, "bus001", false);

        assertEquals(false, bus001.getStopNextStatus(), "test stopForNextStop getter");

        bus001.pressStopButton();

        assertEquals(true, bus001.getStopNextStatus(), "test pressStopButton");

        bus001.removeStopStatus();

        assertEquals(false, bus001.getStopNextStatus(), "test removeStopStatus");
    }

    /** Exercises the ticket and washroom sequence. */
    @Test
    public void testBetweenCityBus() {
        BetweenCityBus bus001 = new BetweenCityBus(123.45, 100.5, 5, 30, 0, 2015, "bus001", 0, 2, false, false);

        assertEquals(2.0, bus001.getTicketPrice(), "test ticket price");

        assertEquals(0, bus001.getTicketSold(), "test initial tickets sold");

        bus001.buyTickets();

        assertEquals(1, bus001.getTicketSold(), "test buyTickets()");

        bus001.cancelTicket();

        assertEquals(0, bus001.getTicketSold(), "test cancelTicket()");

        assertEquals(false, bus001.isWashroomUsed(), "test isWashroomUsed()");

        bus001.useWashRoom();

        assertEquals(true, bus001.isWashroomUsed(), "test useWashRoom()");

        bus001.openWashroom();

        assertEquals(false, bus001.isWashroomUsed(), "test openWashroom()");

        assertEquals(false, bus001.isWashroomClogged(), "test isWashroomClogged()");

        bus001.washroomReportClogged();

        assertEquals(true, bus001.isWashroomClogged(), "test washroomReportClogged()");

        bus001.unclogWashroom();

        assertEquals(false, bus001.isWashroomClogged(), "test unclogWashroom()");
    }

    /** Checks the initial state and state transitions on a concrete Vehicle fixture. */
    @Test
    public void testVehicle() {
        Vehicle vehicle = new Vehicle(123.45, 100.5, 2.5, 30, 10.0, 2015) {};
        assertEquals(123.45, vehicle.getFuelCap(), "fuel capacity");
        assertEquals(100.5, vehicle.getCurrentFuel(), "initial fuel");
        assertEquals(30, vehicle.getSeatCount(), "seat count");
        assertEquals(2015, vehicle.getServiceStartYear(), "service start year");
        assertEquals(10.0, vehicle.getDistanceMoved(), "initial distance");

        vehicle.setCurrentFuel(75.25);
        assertEquals(75.25, vehicle.getCurrentFuel(), "updated fuel");
        assertEquals(123.45, vehicle.getFuelCap(), "fuel capacity after updating fuel");

        vehicle.move();
        assertEquals(12.5, vehicle.getDistanceMoved(), "distance after one move");
        vehicle.move();
        assertEquals(15.0, vehicle.getDistanceMoved(), "distance after two moves");

        vehicle.resetDistanceMoved();
        assertEquals(0.0, vehicle.getDistanceMoved(), "distance after reset");
        vehicle.move();
        assertEquals(2.5, vehicle.getDistanceMoved(), "distance after moving again");
    }

    /** Checks the bus ID and sponsor formatting as sponsors are added. */
    @Test
    public void testBusIdentityAndSponsors() {
        Bus bus = new Bus(100.0, 80.0, 5.0, 30, 0.0, 2015, "B001") {};
        assertEquals("B001", bus.getId(), "bus ID");
        assertEquals("B001 does not have any sponsors", bus.getSponsors(), "no sponsors");
        bus.addSponsor("First");
        assertEquals("B001 is sponsored by First.", bus.getSponsors(), "one sponsor");
        bus.addSponsor("Second");
        assertEquals("B001 is sponsored by First and Second.", bus.getSponsors(), "two sponsors");
    }

    /** Checks that distance lookup rejects a bus whose route has yet to start. */
    @Test
    public void testBusDistanceBeforeRouteStarts() {
        Bus bus = new Bus(100.0, 80.0, 5.0, 30, 0.0, 2015, "B002") {};
        assertThrows(
            IllegalStateException.class,
            () -> bus.getDistanceLeftToStop("Library"),
            "Distance lookup before starting should throw IllegalStateException"
        );
    }

    /** Checks that the first move initializes the route without moving the vehicle. */
    @Test
    public void testBusFirstMove() {
        Bus bus = startBusRoute();
        assertEquals(0.0, bus.getDistanceMoved(), "distance after initializing the route");
    }

    /** Checks that route initialization selects the first added stop. */
    @Test
    public void testBusFirstStop() {
        Bus bus = startBusRoute();
        assertEquals("Library", bus.getBusStopName(), "first stop on the route");
    }

    /** Checks travel to the next stop, distance reset, and wraparound. */
    @Test
    public void testBusMovementAndWraparound() {
        Bus bus = startBusRoute();
        bus.move();
        assertEquals(5.0, bus.getDistanceMoved(), "distance partway to the next stop");
        bus.move();
        assertEquals("Campus", bus.getBusStopName(), "stop after reaching Campus");
        assertEquals(0.0, bus.getDistanceMoved(), "distance after reaching Campus");
        bus.move();
        assertEquals("Library", bus.getBusStopName(), "stop after wrapping to Library");
        assertEquals(0.0, bus.getDistanceMoved(), "distance after wrapping to Library");
    }

    /** Checks distance to the next stop and around the route to the first stop. */
    @Test
    public void testBusRouteDistances() {
        Bus bus = startBusRoute();
        assertEquals(10.0, bus.getDistanceLeftToStop("Campus"), "distance to Campus");
        bus.move();
        assertEquals(5.0, bus.getDistanceLeftToStop("Campus"), "remaining distance to Campus");
        assertEquals(10.0, bus.getDistanceLeftToStop("Library"), "remaining distance around the loop");
    }

    /** Checks that a distance request for an unknown stop is rejected. */
    @Test
    public void testBusUnknownStop() {
        Bus bus = startBusRoute();
        assertThrows(
            IllegalArgumentException.class,
            () -> bus.getDistanceLeftToStop("Unknown"),
            "An unknown stop should throw IllegalArgumentException"
        );
    }

    /** Adds two stops and initializes the bus at the first stop. */
    private static Bus startBusRoute() {
        Bus bus = new Bus(100.0, 80.0, 5.0, 30, 0.0, 2015, "B003") {};
        bus.addBusStop(new BusStop("Library", 10.0));
        bus.addBusStop(new BusStop("Campus", 5.0));
        bus.move();
        return bus;
    }
}