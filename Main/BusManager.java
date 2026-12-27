/**
 * Manages between-city buses and in-city buses
 * Uses separate linked lists to store and manage each type of bus
 *
 * @param <T> the type of bus managed by the system
 */

public class BusManager<T extends Bus> implements ManagementSystem<T> {

    private Node<BetweenCityBus> betweenCityHead; //create empty head for betweenCityBus
    private Node<InCityBus> inCityHead; //create empty head for InCityBus

    /**
     * Constructs a new BusManager with empty linked lists for between-city buses and in-city buses.
     */

    public BusManager() {
        this.betweenCityHead = null; //set to null
        this.inCityHead = null; //set to null
    }

    /**
     * Adds a bus to the appropriate linked list based on its type
     * Supports both InCityBus and BetweenCityBus objects
     *
     * @param bus the bus to add to the management system
     */

    public void add(T bus) {
        //check if bus item is type InCityBus
        if (bus instanceof InCityBus)
        {
            //make new node with bus item
            Node<InCityBus> addingBus = new Node<>((InCityBus) bus);

            if(!this.contains(bus))
            {
                //check if list is empty
                if (this.inCityHead == null)
                {
                    //set head as bus item
                    this.inCityHead = addingBus;
                }
                else
                {
                    //find the last node in the list and set next node to bus item
                    this.inCityHead.getTail().newNext(addingBus);
                }
            }
        }
        //check if bus is type BetweenCityBus
        else if (bus instanceof BetweenCityBus)
        {
            //make new node with bus item
            Node<BetweenCityBus> addingBus = new Node<>((BetweenCityBus) bus);

            if(!this.contains(bus))
            {
                //check if list is empty
                if (this.betweenCityHead == null)
                {
                    //set head as bus item
                    this.betweenCityHead = addingBus;
                }
                else
                {

                    //find the last node in the list and set next node to bus item
                    this.betweenCityHead.getTail().newNext(addingBus);
                }
            }
        }
    }

    /**
     * Checks whether the specified bus exists in the appropriate linked list
     *
     * @param bus the bus to search for
     * @return true if the bus is found, or false otherwise
     */

    public boolean contains(T bus) {

        //check if bus item is type InCityBus
        if (bus instanceof InCityBus) {

            //check if list is empty
            if(this.inCityHead == null) {

                //return boolean
                return false;
            }

            //true if in list and not null using Node class
            return this.inCityHead.getNode((InCityBus) bus) != null;

        } 
        
        //check if bus item is type InCityBus
        else if (bus instanceof BetweenCityBus) {

            //check if list is empty
            if (this.betweenCityHead == null) {

                //return boolean
                return false;
            }

            //true if in list and not null using Node class
            return this.betweenCityHead.getNode((BetweenCityBus) bus) != null;
        }

        //default false
        return false;
    }

    /**
     * Removes the specified bus from its corresponding linked list
     * If the bus is not found, the lists remain unchanged
     *
     * @param bus the bus to remove from the management system
     */

    public void remove(T bus) {

        //check if bus item is InCityBus
        if (bus instanceof InCityBus) {

            //check if list empty
            if (this.inCityHead == null) {

                //print error: list is empty
                System.err.println("List is empty");
                return;
            }

            // cast to InCityBus
            InCityBus removeBus = (InCityBus) bus;

            if (this.inCityHead.getItem().equals(removeBus)) // if the head is the same as the targeted remove
            {
                this.inCityHead = this.inCityHead.nextNode();
            }
            else
            {
                Node<InCityBus> before = this.inCityHead.getNodeBefore(removeBus); // get the before the remove

                if (before != null) // if before existed
                {
                    Node<InCityBus> after = this.inCityHead.getNodeAfter(removeBus);

                    before.newNext(after); // link before node to after and skipping the targeted, target is now deleted
                }
            }
        } 
        
        //check if bus item is type BetweenCityBus
        else if (bus instanceof BetweenCityBus) {

            //check if list is empty
            if (this.betweenCityHead == null) {

                //print error: list is empty
                System.err.println("List is empty");
                return;

            }

            // cast to BetweenCityBus
            BetweenCityBus removeBus = (BetweenCityBus) bus;

            if (this.betweenCityHead.getItem().equals(removeBus)) // if the head is the same as the targeted remove
            {
                this.betweenCityHead = this.betweenCityHead.nextNode();
            }
            else
            {
                Node<BetweenCityBus> before = this.betweenCityHead.getNodeBefore(removeBus); // get the before the remove

                if (before != null) // if before existed
                {
                    Node<BetweenCityBus> after = this.betweenCityHead.getNodeAfter(removeBus);

                    before.newNext(after); // link before node to after and skipping the targeted, target is now deleted
                }
            }
        }
    }

    /**
     * Generates a report containing the IDs of all registered in-city buses
     *
     * @return a string containing the IDs of all in-city buses, or a message indicating that no in-city buses are registered
     */

    public String reportInCityBus() { // go through each node and get their id

        if(this.inCityHead == null)
        {
            return "You have no in city busses registered";
        }

        String result = "";

        Node<InCityBus> current = this.inCityHead;

        while (current != null)
        {
            if(current.nextNode() == null)
            {
                result += current.getItem().getId() + ".";
            }
            else
            {
                result += current.getItem().getId() + ", ";
            }

            current = current.nextNode();
        }
        return result;
    }

    /**
     * Generates a report containing the IDs of all registered between-city buses
     *
     * @return a string containing the IDs of all between-city buses, or a message indicating that no between-city buses are registered
     */

    public String reportBetweenCityBus() {

        if(this.betweenCityHead == null)
        {
            return "You have no between city busses registered";
        }

        String result = "";

        Node<BetweenCityBus> current = this.betweenCityHead;

        while (current != null)
        {
            if(current.nextNode() == null)
            {
                result += current.getItem().getId() + ".";
            }
            else
            {
                result += current.getItem().getId() + ", ";
            }

            current = current.nextNode();
        }
        return result;
    }

    /**
     * Prints a report containing the IDs of all registered in-city and between-city buses
     */

    public void reportAll(){
        
        //call both reports and return string
        System.out.println("In city busses: " + this.reportInCityBus() + "\n" + "Between city buses: " + this.reportBetweenCityBus() + "\n");
    }
}