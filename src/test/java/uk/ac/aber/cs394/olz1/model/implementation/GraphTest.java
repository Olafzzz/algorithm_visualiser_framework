package uk.ac.aber.cs394.olz1.model.implementation;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import uk.ac.aber.cs394.olz1.model.interfaces.IEdge;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for the graph class
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class GraphTest {
    /**
     * Test the construction of the graph
     */
    @Test
    @Order(0)
    void testGraphConstruction(){
        INode node1 = new Node("A",1,1);
        INode node2 = new Node("B",2,2);
        INode node3 = new Node("C",3,3 );
        IEdge edge1 = new Edge(node1,node2,5);
        IEdge edge2 = new Edge(node2,node3,3);
        IGraph graph = new Graph();
    }

    /**
     * Test adding a node into the graph and retrieving it
     */
    @Test
    @Order(5)
    void testGraphAddNodeAndRetrieve(){
        INode node1 = new Node("A",1,1);
        INode node2 = new Node("B",2,2);
        INode node3 = new Node("C",3,3 );
        IEdge edge1 = new Edge(node1,node2,5);
        IEdge edge2 = new Edge(node2,node3,3);
        IGraph graph = new Graph();

        graph.addNode(node1);

        assertTrue(graph.getNodes().contains(node1));

    }

    /**
     * Test adding an edge into the graph and retrieve it
     */
    @Test
    @Order(10)
    void testGraphAddEdgeAndRetrieve(){
        INode node1 = new Node("A",1,1);
        INode node2 = new Node("B",2,2);
        INode node3 = new Node("C",3,3 );
        IEdge edge1 = new Edge(node1,node2,5);
        IEdge edge2 = new Edge(node2,node3,3);
        IGraph graph = new Graph();

        graph.addNode(node1);
        graph.addNode(node2);
        graph.addEdge(edge1);

        assertEquals(edge1, graph.getEdge(node1, node2));
    }

    /**
     * Test that tests the retrieving neighbours for a node.
     * Have node1 have an outgoing edge to node2 and node3 meaning both are neighbours.
     * Retrieve the Neighbours into the collection.
     * Check if node2 is a neighbour then check if node3 is also a neighbour.
     * Check the expected size of the neighbour collection to be 2.
     */
    @Test
    @Order(15)
    void testGraphGetNeighbours(){
        INode node1 = new Node("A",1,1);
        INode node2 = new Node("B",2,2);
        INode node3 = new Node("C",3,3 );
        IEdge edge1 = new Edge(node1,node2,5);
        IEdge edge2 = new Edge(node2,node3,3);
        IEdge edge3 = new Edge(node1,node3,2);
        IGraph graph = new Graph();

        graph.addNode(node1);
        graph.addNode(node2);
        graph.addNode(node3);
        graph.addEdge(edge1);
        graph.addEdge(edge2);
        graph.addEdge(edge3);

        Collection<INode> neighbours = graph.getNeighbours(node1);
        assertTrue(neighbours.contains(node2));
        assertTrue(neighbours.contains(node3));
        assertEquals(2, neighbours.size());
    }

    /**
     * Test that tests if graph reset works.
     * Set one of the nodes to have the visited status.
     * Reset the graph.
     * Check if isVisited is false.
     */
    @Test
    @Order(20)
    void testGraphReset(){
        INode node1 = new Node("A",1,1);
        INode node2 = new Node("B",2,2);
        INode node3 = new Node("C",3,3 );

        node1.setVisited(true);

        IEdge edge1 = new Edge(node1,node2,5);
        IEdge edge2 = new Edge(node2,node3,3);
        IEdge edge3 = new Edge(node1,node3,2);
        IGraph graph = new Graph();

        graph.addNode(node1);
        graph.addNode(node2);
        graph.addNode(node3);
        graph.addEdge(edge1);
        graph.addEdge(edge2);
        graph.addEdge(edge3);

        graph.reset();

        assertFalse(node1.isVisited());
    }

    /**
     * Test to check getters and setters for start node
     */
    @Test
    @Order(25)
    void testStartNode(){
        INode node1 = new Node("A",1,1);
        IGraph graph = new Graph();
        graph.setStartNode(node1);
        assertEquals(node1, graph.getStartNode());
    }

    /**
     * Test to check getters and setters for end node
     */
    @Test
    @Order(30)
    void testEndNode(){
        INode node1 = new Node("A",1,1);
        IGraph graph = new Graph();
        graph.setEndNode(node1);
        assertEquals(node1, graph.getEndNode());
    }

    /**
     * Test to check getters and setters for an error message
     */
    @Test
    @Order(35)
    void testErrorMessage(){
        IGraph graph = new Graph();
        graph.setErrorMessage("Error");
        assertEquals("Error", graph.getErrorMessage());
    }

    /**
     * Test to check getters and setters for directed indication
     */
    @Test
    @Order(40)
    void testDirected(){
        IGraph graph = new Graph();
        graph.setDirected(true);
        assertTrue(graph.isDirected());
    }

    /**
     * Test to check getters and setters for the exploreAll check
     */
    @Test
    @Order(45)
    void testExploreAll(){
        IGraph graph = new Graph();
        graph.setExploreAll(true);
        assertTrue(graph.exploreAllCheck());
    }
}
