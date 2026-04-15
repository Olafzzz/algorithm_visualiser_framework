package uk.ac.aber.cs394.olz1.model.interfaces;

/**
 * This class represents the edges of the graph.
 * The class that implements this interface must have a constructor method Edge(INode source, INode target, double weight)
 */

public interface IEdge {
    /**
     * gets the source node of the edge
     * @return source node
     */
    INode getSource();

    /**
     * gets the target node of the edge
     * @return target node
     */
    INode getTarget();

    /**
     * gets the weight of the edge
     * @return weight of edge
     */
    double getWeight();

    /**
     * Gets the weight visualised boolean of the edge in order to determine if the weight has been visualised.
     * @return boolean weightVisualised (true if visualised)
     */
    boolean isWeightVisualised();

    /**
     * Sets if weightVisualised boolean of the edge to true or false. (Originally false)
     * @param visualised either true or false to determine if the weight has been visualised.
     */
    void setWeightVisualised(boolean visualised);

}
