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

    /**
     * Test to test that dfs can be initialised.
     */
    @Test
    @Order(0)
    void initialisationOfDFS(){
        //Get the test graph and initialise the start and end node to null
        IGraph graph = createTestGraph("dev/GraphFilesForTesting/BFS_DFS_Shortest_Path_Directed.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        //Initialise the dfs
        DFSImplementation dfs = new DFSImplementation();
        dfs.start(graph, start, end);

        //Run next step once to mark it as started.
        dfs.nextStep();

        assertTrue(dfs.hasStarted);
    }

    /**
     * Test to test the dfs traversal on a directed graph.
     */
    @Test
    @Order(5)
    void testDFSTraversalDirected(){
        //Get the test graph and initialise the start and end node to null
        IGraph graph = createTestGraph("dev/GraphFilesForTesting/BFS_DFS_Shortest_Path_Directed.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        //Initialise the dfs
        DFSImplementation dfs = new DFSImplementation();
        dfs.start(graph, start, end);

        //As no button is being pressed to step through loop through the dfs until it has no next step to simulate user stepping through
        String finalPath = "";
        while(dfs.hasNextStep()){
            TraversalStep step = dfs.nextStep();
            if(step.getPath() != null){
                finalPath = step.getPath().reversed().toString();
            }
        }
        assertEquals("[A, D, C]", finalPath);
    }

    /**
     * Test to check how the search responds to no path between start and end node exists.
     */
    @Test
    @Order(10)
    void testDFSTraversalFailure(){
        IGraph graph = createTestGraph("dev/GraphFilesForTesting/UnreachableEndNodePathfinding.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        DFSImplementation dfs = new DFSImplementation();
        dfs.start(graph, start, end);

        if(!graph.exploreAllCheck()){
            while(dfs.hasNextStep()){
                dfs.nextStep();
            }
            assertFalse(end.isVisited());
        }

    }

    /**
     * Tests to see if the algorithm finds the shortest path on an undirected graph.
     * Same graph structure as for the first test but the edges are now undirected so C is reachable from B.
     * This should have no change on the order of traversal for DFS.
     */
    @Test
    @Order(15)
    void testDFSTraversalUndirected(){
        IGraph graph = createTestGraph("dev/GraphFilesForTesting/BFS_DFS_Shortest_Path_Undirected.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();

        //Initialise the dfs
        DFSImplementation dfs = new DFSImplementation();
        dfs.start(graph, start, end);

        //As no button is being pressed to step through loop through the dfs until it has no next step to simulate user stepping through
        String finalPath = "";
        while(dfs.hasNextStep()){
            TraversalStep step = dfs.nextStep();
            if(step.getPath() != null){
                finalPath = step.getPath().reversed().toString();
            }
        }
        //Unlike BFS the DFS search path should not change so the final path should be A -> D -> C
        assertEquals("[A, D, C]", finalPath);
    }

    /**
     * Test to check all nodes get visited when explore nodes is checked
     * For the file attached the nodes are A B C D and the graph is undirected. All nodes are reachable.
     */
    @Test
    @Order(20)
    void testDFSTraversalExploreAll() {
        IGraph graph = createTestGraph("dev/GraphFilesForTesting/ExploreAllNodesTest.txt");
        INode start = graph.getStartNode();
        INode end = graph.getEndNode();
        graph.setExploreAll(true);
        //Initialise the dfs
        DFSImplementation dfs = new DFSImplementation();
        dfs.start(graph, start, end);

        //As no button is being pressed to step through loop through the dfs until it has no next step to simulate user stepping through
        while (dfs.hasNextStep()) {
            dfs.nextStep();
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
