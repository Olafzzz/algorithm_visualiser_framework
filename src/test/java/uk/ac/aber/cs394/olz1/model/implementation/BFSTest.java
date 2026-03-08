package uk.ac.aber.cs394.olz1.model.implementation;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import uk.ac.aber.cs394.olz1.model.interfaces.IEdge;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test for the BFS implementation
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BFSTest {
    /**
     * Helper function that creates a graph
     * @return graph for bfs to traverse
     */
    static private IGraph createTestGraph(){

        INode node1 = new Node("A",1,1);
        INode node2 = new Node("B",2,2);
        INode node3 = new Node("C",3,3 );
        INode node4 = new Node("D",5,5 );
        IEdge edge1 = new Edge(node1,node2,5);
        IEdge edge2 = new Edge(node2,node3,3);
        IEdge edge3 = new Edge(node3,node4,3);
        IEdge edge4 = new Edge(node1,node3,3);
        IGraph graph = new Graph();

        graph.addNode(node1);
        graph.addNode(node2);
        graph.addNode(node3);
        graph.addNode(node4);

        graph.addEdge(edge1);
        graph.addEdge(edge2);
        graph.addEdge(edge3);
        graph.addEdge(edge4);

        return graph;
    }

    /**
     * Test to test the bfs traversal
     */
    @Test
    @Order(0)
    void testBFSTraversal(){
        //Get the test graph and initialise the start and end node to null
        IGraph graph = createTestGraph();
        INode start = null;
        INode end = null ;

        //Get start node from graph
        for(INode node : graph.getNodes()){
            if(node.getId().equals("A")){
                start = node;
                break;
            }
        }

        //Get end node from graph
        for(INode node : graph.getNodes()){
            if(node.getId().equals("C")){
                end = node;
                break;
            }
        }

        //Initialise the bfs
        BFSImplementation bfs = new BFSImplementation();
        bfs.start(graph, start, end);

        //As no button is being pressed to step through loop through the bfs until it has no next step to simulate user stepping through
        while(bfs.hasNextStep()){
            TraversalStep step = bfs.nextStep();
            System.out.println(step.getMessage());
        }
        assertTrue(end.isVisited());
    }



}
