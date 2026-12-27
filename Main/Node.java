/**
 * Represents a node in a generic singly linked list
 * Each node stores an item and a reference to the next node in the list
 * 
 * @param <T> the type of item stored in the node
 */

public class Node<T>
{
    private T item;
    private Node<T> next;

    /**
     * Constructs a new node containing an item
     *
     * @param item the item to store in this node
     */

    public Node(T item)
    {
        if(item == null)
        {
            throw new IllegalArgumentException("Node's item cannot be null");
        }

        this.item = item;
    }

    public T getItem()
    {
        return this.item;
    }

    /**
     * Returns the next node in the linked list
     *
     * @return the next node, or null if this is the last node
     */

    public Node<T> nextNode()
    {
        return this.next;
    }

    /**
     * Sets the next node in the linked list
     *
     * @param newNode the node to link after this node
     */

    public void newNext(Node<T> newNode)
    {
        this.next = newNode;
    }

    /**
     * Searches linked list for a node containing the specified item
     * This method should be called from the head of the list
     *
     * @param item the item to search for
     * @return the node containing the item, or null if not found
     */

    public Node<T> getNode(T item) // use this from head ONLY
    {
        // return null if not found

        Node<T> current = this; // head

        while(current != null && !current.getItem().equals(item))
        {current = current.nextNode();}

        return current;
    }

    /**
     * Finds the node immediately before the node containing the specified item
     * This method should be called from the head of the list
     *
     * @param item the item to search for
     * @return the node before the specified item, or null if not found
     */

    public Node<T> getNodeBefore(T item) // use this from head ONLY
    {
        // return null if not found

        if(this.getItem().equals(item)) {return null;} // if is equal to head

        Node<T> before = this; // head

        while(before.nextNode() != null && !before.nextNode().getItem().equals(item))
        {
            before = before.nextNode();
        }
        
        if(before.nextNode() == null) {
            return null;
        }
        return before;
    }

    /**
     * Finds the node immediately after the node containing the specified item
     * This method should be called from the head of the list
     *
     * @param item the item to search for
     * @return the node after the specified item, or null if not found
     */

    public Node<T> getNodeAfter(T item) // use this from head ONLY
    {
        // return null if not found

        Node<T> current = this; // head

        while(current != null && !current.getItem().equals(item))
        {current = current.nextNode();}

        if(current == null || current.nextNode() == null) {return null;}

        return current.nextNode();
    }

    /**
     * Finds the last node in the linked list
     * This method should be called from the head of the list
     *
     * @return the last node in the linked list
     */

    public Node<T> getTail() // use this from head ONLY
    {
        Node<T> current = this; // head

        while(current.nextNode() != null)
        {current = current.nextNode();}

        return current;
    }

    /**
     * Counts the number of nodes in the linked list
     * This method should be called from the head of the list
     *
     * @return the total number of nodes in the list
     */

    public int size() // use this from head ONLY
    {
        Node<T> head = this; //head
        int count = 1;

        while(head.nextNode() != null){head = head.nextNode(); count++;}

        return count;
    }
}