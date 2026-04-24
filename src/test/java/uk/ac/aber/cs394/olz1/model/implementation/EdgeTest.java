package uk.ac.aber.cs394.olz1.model.implementation;


import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import uk.ac.aber.cs394.olz1.model.interfaces.IEdge;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Used for testing methods for the edge class
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class EdgeTest {

    /**
     * Test to test the construction of an edge
     */
    @Test
    @Order(0)
    void testEdgeConstruction(){
        INode node1 = new Node("A",1,1);
        INode node2 = new Node("B",2,2);
        IEdge edge = new Edge(node1,node2,5);
        assertNotNull(edge);
    }

    /**
     * Test to test retrieving the source node of an edge
     */
    @Test
    @Order(5)
    void testEdgeGetSource(){
        INode node1 = new Node("A",1,1);
        INode node2 = new Node("B",2,2);
        IEdge edge = new Edge(node1,node2,5);
        assertEquals(node1,edge.getSource());
    }

    /**
     * Test to test retrieving the target node of an edge
     */
    @Test
    @Order(10)
    void testEdgeGetTarget(){
        INode node1 = new Node("A",1,1);
        INode node2 = new Node("B",2,2);
        IEdge edge = new Edge(node1,node2,5);
        assertEquals(node2,edge.getTarget());
    }

    /**
     * Test to test retrieving the weight of an edge
     */
    @Test
    @Order(15)
    void testEdgeGetWeight(){
        INode node1 = new Node("A",1,1);
        INode node2 = new Node("B",2,2);
        IEdge edge = new Edge(node1,node2,5);
        assertEquals(5,edge.getWeight());
    }

    /**
     * Tests to check if weight visualised boolean works
     */
    @Test
    @Order(20)
    void testWeightVisualised(){
        INode node1 = new Node("A",1,1);
        INode node2 = new Node("B",2,2);
        IEdge edge = new Edge(node1,node2,5);
        edge.setWeightVisualised(true);
        assertTrue(edge.isWeightVisualised());
    }


}
