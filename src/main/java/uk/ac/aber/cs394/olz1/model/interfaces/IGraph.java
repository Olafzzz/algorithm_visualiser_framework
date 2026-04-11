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
     * Method that retrieves the node by matching the provided id with a node of the same id
     * @param id of node that needs to be retrieved
     * @return INode node with matching  id
     */
    INode getNodeById(String id);

    /**
     * Sets all the nodes in the graph to not visited
     */
    void reset();

    /**
     * Sets the start node for the graph traversal
     * @param startNode
     */
    void setStartNode(INode startNode);

    /**
     * Sets the end node for the graph traversal
     * @param endNode
     */
    void setEndNode(INode endNode);

    /**
     * Returns the start node
     * @return the start node
     */
    INode getStartNode();

    /**
     * Returns the end node
     * @return the end node
     */
    INode getEndNode();

    /**
     * Sets the error message when trying to load in the graph
     * @param errorMessage to be displayed on the UI when the graph is invalid.
     */
    void setErrorMessage(String errorMessage);

    /**
     * @return errorMessage to be displayed on the UI when the graph is invalid.
     */
    String getErrorMessage();

    /**
     * Method that sets whether the graph traversal is directed or not.
     * @param directed to indicate path of traversal and edges that need to be formed.
     */
    void setDirected(boolean directed);

    /**
     * @return directed to check whether the graph is directed or not.
     */
    boolean isDirected();

    /**
     *Indicator if the graph file is set to explore all nodes (true) or find a path between two nodes (false)
     * @param exploreAll is the boolean to indicate what graph traversal will occur.
     */
    void setExploreAll(boolean exploreAll);

    /**
     * @return exploreAll to check what traversal to do.
     */
    boolean exploreAllCheck();


}
