package uk.ac.aber.cs394.olz1.model.interfaces;

import java.util.Collection;

/**
 *  This class represents the graph
 */

public interface IGraph {
    /**
     * Adds a node onto the graph
     * @param node
     */
    void addNode(INode node);

    /**
     * Adds an edge into the graph
     * @param edge
     */
    void addEdge(IEdge edge);
    /**
     * Returns all nodes in the graph
     * @return all nodes
     */
    Collection<INode> getNodes();

    /**
     * Returns all edges in the graph
     * @return all edges
     */
    Collection<IEdge> getEdges();

    /**
     * Returns all the neighboring nodes of a given node
     * @param node the node we want the neighbors of
     * @return all neighboring nodes
     */
    Collection<INode> getNeighbours(INode node);

    /**
     * Returns the edge between two given nodes
     * @param sourceNode the node that is the outgoing node
     * @param targetNode the node that is the incoming node
     * @return the edge between those nodes
     */

    IEdge getEdge(INode sourceNode, INode targetNode);

    /**
     * Sets all the nodes in the graph to not visited
     */
    void reset();


}
