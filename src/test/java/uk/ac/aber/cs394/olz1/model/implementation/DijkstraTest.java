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

    /**
     * Test to test that Dijkstra can be initialised.
     */
    @Test
    @Order(0)
    void initialisationOfDijkstra(){
        //Get the test graph and initialise the start and end node to null
        IGraph graph = createTestGraph("dev/GraphFilesForTesting/DijkstraShortestPathTestFile.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        //Initialise Dijkstra
        DijkstraImplementation dijkstra = new DijkstraImplementation();
        dijkstra.start(graph, start, end);

        //Run next step once to mark it as started.
        dijkstra.nextStep();

        assertTrue(dijkstra.hasStarted);
    }

    /**
     * Test to test the Dijkstra traversal on a directed graph.
     * Although A to B edge exists it's weight is higher than A->C then C->B so correct traversal should be A->C->B.
     */
    @Test
    @Order(5)
    void testDijkstraTraversalShortest(){
        //Get the test graph and initialise the start and end node to null
        IGraph graph = createTestGraph("dev/GraphFilesForTesting/DijkstraShortestPathTestFile.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        //Initialise Dijkstra
        DijkstraImplementation dijkstra = new DijkstraImplementation();
        dijkstra.start(graph, start, end);

        //As no button is being pressed to step through loop through the dijkstra until it has no next step to simulate user stepping through
        String finalPath = "";
        while(dijkstra.hasNextStep()){
            TraversalStep step = dijkstra.nextStep();
            if(step.getPath() != null){
                finalPath = step.getPath().reversed().toString();
            }
        }
        assertEquals("[A, C, B]", finalPath);
    }

    /**
     * Test to check how the search responds to no path between start and end node exists.
     */
    @Test
    @Order(10)
    void testDijkstraTraversalFailure(){
        IGraph graph = createTestGraph("dev/GraphFilesForTesting/UnreachableEndNodePathfinding.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        //Initialise Dijkstra
        DijkstraImplementation dijkstra = new DijkstraImplementation();
        dijkstra.start(graph, start, end);

        //As no button is being pressed to step through loop through dijkstra traversal until it has no next step to simulate user stepping through
        while(dijkstra.hasNextStep()){
            dijkstra.nextStep();
        }

        assertFalse(end.isVisited());

    }

    /**
     * Test to test the Dijkstra traversal on a directed graph.
     * Although A to B edge exists it's weight is higher than A->C then C->B but there is no edge between C and B therefore A->B is forced.
     */
    @Test
    @Order(15)
    void testDijkstraTraversalShortestDirected(){
        //Get the test graph and initialise the start and end node to null
        IGraph graph = createTestGraph("dev/GraphFilesForTesting/DijkstraShortestDirectedFile.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        //Initialise Dijkstra
        DijkstraImplementation dijkstra = new DijkstraImplementation();
        dijkstra.start(graph, start, end);

        //As no button is being pressed to step through loop through the dijkstra until it has no next step to simulate user stepping through
        String finalPath = "";
        while(dijkstra.hasNextStep()){
            TraversalStep step = dijkstra.nextStep();
            if(step.getPath() != null){
                finalPath = step.getPath().reversed().toString();
            }
        }
        assertEquals("[A, B]", finalPath);
    }

    /**
     * Tests to see if the algorithm finds the shortest path on an undirected graph.
     * Same graph structure as for the first test but the edges are now undirected so C is reachable from B.
     */
    @Test
    @Order(20)
    void testDijkstraTraversalShortestUndirected(){
        IGraph graph = createTestGraph("dev/GraphFilesForTesting/DijkstraShortestUndirectedFile.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        //Initialise Dijkstra
        DijkstraImplementation dijkstra = new DijkstraImplementation();
        dijkstra.start(graph, start, end);

        //As no button is being pressed to step through loop through the dijkstra until it has no next step to simulate user stepping through
        String finalPath = "";
        while(dijkstra.hasNextStep()){
            TraversalStep step = dijkstra.nextStep();
            if(step.getPath() != null){
                finalPath = step.getPath().reversed().toString();
            }
        }
        //There now is an edge between C and B as graph is undirected therefore for correct Dijkstra implementation the path will be A->C->B.
        assertEquals("[A, C, B]", finalPath);
    }

    /**
     * Test to check all nodes get visited when explore nodes is checked
     * For the file attached the nodes are A B C D and the graph is undirected. All nodes are reachable.
     */
    @Test
    @Order(25)
    void testDijkstraTraversalExploreAll() {
        IGraph graph = createTestGraph("dev/GraphFilesForTesting/ExploreAllNodesTest.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();
        graph.setExploreAll(true);
        //Initialise Dijkstra
        DijkstraImplementation dijkstra = new DijkstraImplementation();
        dijkstra.start(graph, start, end);

        //As no button is being pressed to step through loop through the dijkstra until it has no next step to simulate user stepping through

        while(dijkstra.hasNextStep()){
            dijkstra.nextStep();
        }
        //Assume all nodes have been visited
        boolean allVisited = true;
        //Go through all the nodes in the graph if any left unvisited mark allVisited as false
        for(INode node: graph.getNodes()){
            if(!node.isVisited()){
                allVisited = false;
            }
        }
        assertTrue(allVisited);
    }

}
