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

    boolean isWeightVisualised();

    void setWeightVisualised(boolean visualised);

}
