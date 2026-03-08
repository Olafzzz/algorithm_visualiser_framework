package uk.ac.aber.cs394.olz1.model.implementation;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Used for testing methods of the node class
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class NodeTest {

    /**
     * Test to check the construction of the node
     */
    @Test
    @Order(0)
    void testNodeConstruction(){
        INode node1 = new Node("A",0,2);
        assertEquals("A",node1.getId());
    }

    /**
     * Test to check that the node's id
     */
    @Test
    @Order(5)
    void testNodeId(){
        INode node1 = new Node("A",0,2);
        assertEquals("A",node1.getId());
    }

    /**
     * Test to check the node's x co-ordinate
     */
    @Test
    @Order(10)
    void testNodeXcoordinate(){
        INode node1 = new Node("A",0,2);
        assertEquals(0, node1.getX());
    }

    /**
     * Test to check the node's y co-ordinate
     */
    @Test
    @Order(15)
    void testNodeYcoordinate(){
        INode node1 = new Node("A",0,2);
        assertEquals(2, node1.getY());
    }


    /**
     * Test to check that when a node is set to visited it returns true
     */
    @Test
    @Order(20)
    void testSetVisited(){
        INode node1 = new Node("A",0,2);
        node1.setVisited(true);
        assertTrue(node1.isVisited());
    }

}
