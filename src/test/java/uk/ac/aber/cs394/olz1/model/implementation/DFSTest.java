package uk.ac.aber.cs394.olz1.model.implementation;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;
import uk.ac.aber.cs394.olz1.util.GraphTextLoader;


import static org.junit.jupiter.api.Assertions.*;

/**
 * Test for the DFS implementation
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DFSTest {
    /**
     * Helper function that creates a graph
     * @return graph for dfs to traverse
     */
    static private IGraph createTestGraph(String filepath){

        GraphTextLoader loader = new GraphTextLoader();
        IGraph graph;
        graph = loader.LoadGraph(filepath);
        return graph;
    }

    @Test
    @Order(0)
    void testDFSTraversalSuccess(){
        //Get the test graph and initialise the start and end node to null

        IGraph graph = createTestGraph("dev/GraphExampleFiles/GraphTextFileExample.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        //Initialise the dfs
        DFSImplementation dfs = new DFSImplementation();
        dfs.start(graph, start, end);

        //As no button is being pressed to step through loop through the bfs until it has no next step to simulate user stepping through
        while(dfs.hasNextStep()){
            TraversalStep step = dfs.nextStep();
            System.out.println(step.getMessage());
        }
        assertTrue(end.isVisited());
    }

    /**
     * Test to check how the search responds to no path between start and end node exists.
     */
    @Test
    @Order(5)
    void testDFSTraversalFailure(){
        IGraph graph = createTestGraph("dev/GraphExampleFiles/ImpossibleGraph.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        DFSImplementation dfs = new DFSImplementation();
        dfs.start(graph, start, end);
        if(!graph.exploreAllCheck()){
            while(dfs.hasNextStep()){
                TraversalStep step = dfs.nextStep();
                System.out.println(step.getMessage());
            }
            assertFalse(end.isVisited());
        }
        else{
            assertTrue(end.isVisited());
            System.out.println("Explore all mode selected");
        }

    }

    /**
     * Tests if the longer path is still visited correctly.
     */
    @Test
    @Order(10)
    void testDFSTraversalLonger(){
        IGraph graph = createTestGraph("dev/GraphExampleFiles/MoreComplexGraph.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        DFSImplementation dfs = new DFSImplementation();
        dfs.start(graph, start, end);

        while(dfs.hasNextStep()){
            TraversalStep step = dfs.nextStep();
            System.out.println(step.getMessage());
        }
        assertTrue(end.isVisited());
    }

}
