package uk.ac.aber.cs394.olz1.model.implementation;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import uk.ac.aber.cs394.olz1.model.interfaces.IEdge;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;
import uk.ac.aber.cs394.olz1.util.GraphTextLoader;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test for the BFS implementation
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BFSTest {
    /**
     * Helper function that creates a graph
     * @return graph for bfs to traverse
     */
    static private IGraph createTestGraph(String filepath){

        GraphTextLoader loader = new GraphTextLoader();
        IGraph graph = new Graph();
        graph = loader.LoadGraph(filepath);
        return graph;
    }

    /**
     * Test to test the bfs traversal
     */
    @Test
    @Order(0)
    void testBFSTraversalSuccess(){
        //Get the test graph and initialise the start and end node to null
        IGraph graph = createTestGraph("C:/Users/zajac/Desktop/MAJOR PROJECT/GraphTextFileExample.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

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

    /**
     * Test to check how the search responds to no path between start and end node exists.
     */
    @Test
    @Order(5)
    void testBFSTraversalFailure(){
        IGraph graph = createTestGraph("C:/Users/zajac/Desktop/MAJOR PROJECT/GraphTextFileFailure.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        BFSImplementation bfs = new BFSImplementation();
        bfs.start(graph, start, end);

        while(bfs.hasNextStep()){
            TraversalStep step = bfs.nextStep();
            System.out.println(step.getMessage());
        }
        assertFalse(end.isVisited());
    }

    @Test
    @Order(10)
    void testBFSTraversalShortest(){
        IGraph graph = createTestGraph("C:/Users/zajac/Desktop/MAJOR PROJECT/ShortestPath.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        BFSImplementation bfs = new BFSImplementation();
        bfs.start(graph, start, end);

        while(bfs.hasNextStep()){
            TraversalStep step = bfs.nextStep();
            System.out.println(step.getMessage());
        }
        assertTrue(end.isVisited());
    }


}
