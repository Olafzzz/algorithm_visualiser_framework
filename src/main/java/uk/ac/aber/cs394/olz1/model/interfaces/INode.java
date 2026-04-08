package uk.ac.aber.cs394.olz1.model.interfaces;

/**
 * This class represents the node of the graph.
 * The class that implements this interface must have a constructor method Node(String id, double x, double y)
 */
public interface INode {

    /**
     * Returns the id of a given node
     * @return id of node
     */
    String getId();

    /**
     * Returns the x co-ordinate of the given node on the graph
     * @return x co-ordinate of node
     */
    double getX();

    /**
     * Returns the y co-ordinate of the given node on the graph
     * @return y co-ordinate of node
     */
    double getY();

    /**
     * Sets the boolean value if a node has been visited or not
     * @param visited boolean to set true if node has been visited / false if not
     */
    void setVisited(boolean visited);

    /**
     * Retrieves information to see if a node has been visited or not
     * @return the state of visited of a node
     */
    boolean isVisited();

    /**
     * Returns the current weight of the node.
     * @return weight.
     */
    double getWeight();

    /**
     * Set and update the weight of the node.
     * @param weight the value that the weight needs to be updated to.
     */
    void setWeight(double weight);
}
