package uk.ac.aber.cs394.olz1.model.interfaces;

import uk.ac.aber.cs394.olz1.model.implementation.TraversalStep;

/**
 * This class represents the interface for the algorithms that are going to traverse the graphs
 */
public interface IAlgorithm {
    /**
     * The start method ensures that before an algorithm runs it has the information about the graph, and start / end nodes
     * This will also be used to reset any parameters on start
     * @param graph is the graph the algorithm is going to traverse
     * @param startNode is the starting node of the traversal
     * @param endNode is the goal node of the traversal
     */
    void start(IGraph graph, INode startNode, INode endNode);

    /**
     * Checks if the algorithm has a next step or has it finished
     * @return false if traversal has ended
     */
    boolean hasNextStep();

    /**
     * Singular step of the algorithm whether that is checking a node or an edge or finishing it allows the algorithm to
     * be clicked through and each step to be divided.
     * @return TraversalStep to be used to identify the type of step as well as the nodes and edges in order to be able
     * to deal with the information in the front end.
     */
    TraversalStep nextStep();
}
