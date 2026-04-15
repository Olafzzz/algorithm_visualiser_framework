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
 * Test for the Dijkstra implementation
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DijkstraTest {

    static private IGraph createTestGraph(String filepath){

        GraphTextLoader loader = new GraphTextLoader();
        IGraph graph;
        graph = loader.LoadGraph(filepath);
        return graph;
    }
    
    @Test
    @Order(0)
    void testDijkstraTraversalSuccess(){
        
        //Get the test graph and initialise the start and end node to null

        IGraph graph = createTestGraph("dev/GraphExampleFiles/GraphTextFileExample.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        //Initialise the dfs
        DijkstraImplementation dijkstra = new DijkstraImplementation();
        dijkstra.start(graph, start, end);

        //As no button is being pressed to step through loop through the bfs until it has no next step to simulate user stepping through
        while(dijkstra.hasNextStep()){
            TraversalStep step = dijkstra.nextStep();
            System.out.println(step.getMessage());
        }
        assertTrue(end.isVisited());
    }

    /**
     * Test to check how the search responds to no path between start and end node exists.
     */
    @Test
    @Order(5)
    void testDijkstraTraversalFailure(){
        IGraph graph = createTestGraph("dev/GraphExampleFiles/ImpossibleGraph.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        DijkstraImplementation dijkstra = new DijkstraImplementation();
        dijkstra.start(graph, start, end);
        if(!graph.exploreAllCheck()){
            while(dijkstra.hasNextStep()){
                TraversalStep step = dijkstra.nextStep();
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
     * Tests if shortest path is visited.
     * Works as A is connected to B but the weight of the edge is larger than A to C then C to B. Checks if path returned is A C B.
     */
    @Test
    @Order(10)
    void testDijkstraTraversalShortest(){
        IGraph graph = createTestGraph("dev/GraphExampleFiles/GraphTextFileExample.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        DijkstraImplementation dijkstra = new DijkstraImplementation();
        dijkstra.start(graph, start, end);
        String finalPath = "";
        while(dijkstra.hasNextStep()){
            TraversalStep step = dijkstra.nextStep();
            System.out.println(step.getMessage());
            if(step.getPath() != null){
                finalPath = step.getPath().reversed().toString();
            }
        }
        assertEquals("[A, C, B]", finalPath);
    }

}
