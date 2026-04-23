package uk.ac.aber.cs394.olz1.model.implementation;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.util.GraphTextLoader;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class GraphTextLoaderTest {
    /**
     * Helper function that creates a graph
     * @return graph that might or might not contain errors based on the file provided. Tests check if right errors are displayed.
     *
     */
    static private IGraph createTestGraph(String filepath){
        GraphTextLoader loader = new GraphTextLoader();
        IGraph graph;
        graph = loader.LoadGraph(filepath);
        return graph;
    }

    /**
     * Test for loading a working graph file expecting no error.
     */
    @Test
    @Order(0)
    void loadWorkingGraph(){
        IGraph graph= createTestGraph("dev/GraphFilesForTesting/WorkingGraph.txt");
        String errorMessage;
        if(graph.getErrorMessage() != null){
            errorMessage = graph.getErrorMessage();
        }
        else{
            errorMessage = "No error loading graph.";
        }
        assertEquals("No error loading graph.", errorMessage);
    }

    /**
     * Test for loading a graph file with missing edges.
     */
    @Test
    @Order(5)
    void loadMissingAllEdges(){
        IGraph graph= createTestGraph("dev/GraphFilesForTesting/MissingAllEdgesTextFile.txt");
        String errorMessage;
        if(graph.getErrorMessage() != null){
            errorMessage = graph.getErrorMessage();
        }
        else{
            errorMessage = "No error loading graph.";
        }
        assertEquals("Missing line(s): No edges provided.", errorMessage);
    }

    /**
     * Test for loading a graph file with missing nodes.
     */
    @Test
    @Order(10)
    void loadMissingAllNodes(){
        IGraph graph= createTestGraph("dev/GraphFilesForTesting/MissingAllNodesTestFile.txt");
        String errorMessage;
        if(graph.getErrorMessage() != null){
            errorMessage = graph.getErrorMessage();
        }
        else{
            errorMessage = "No error loading graph.";
        }
        assertEquals("Missing line(s): No nodes provided.", errorMessage);
    }

    /**
     * Test for loading a graph file with missing edge components.
     */
    @Test
    @Order(15)
    void loadMissingEdgeComponents(){
        IGraph graph= createTestGraph("dev/GraphFilesForTesting/MissingEdgeComponentsFile.txt");
        String errorMessage;
        if(graph.getErrorMessage() != null){
            errorMessage = graph.getErrorMessage();
        }
        else{
            errorMessage = "No error loading graph.";
        }
        assertEquals("Invalid Edge(s): Missing Edge Components", errorMessage);
    }

    /**
     * Test for loading a graph file with missing node components.
     */
    @Test
    @Order(20)
    void loadMissingNodeComponents(){
        IGraph graph= createTestGraph("dev/GraphFilesForTesting/MissingNodeComponentsFile.txt");
        String errorMessage;
        if(graph.getErrorMessage() != null){
            errorMessage = graph.getErrorMessage();
        }
        else{
            errorMessage = "No error loading graph.";
        }
        assertEquals("Invalid Node(s): Missing Node Components", errorMessage);
    }

    /**
     * Test for loading a graph file with an edge that connects to a non-existent node.
     */
    @Test
    @Order(25)
    void loadEdgeConnectedToMissingNode(){
        IGraph graph= createTestGraph("dev/GraphFilesForTesting/CreateEdgeWithMissingNode.txt");
        String errorMessage;
        if(graph.getErrorMessage() != null){
            errorMessage = graph.getErrorMessage();
        }
        else{
            errorMessage = "No error loading graph.";
        }
        assertEquals("Invalid Edge(s): Edge connects non existent node(s).", errorMessage);
    }

    /**
     * Test for loading a graph file with an edge that has a negative weight value.
     */
    @Test
    @Order(30)
    void loadNegativeEdgeWeights(){
        IGraph graph= createTestGraph("dev/GraphFilesForTesting/NegativeWeightFile.txt");
        String errorMessage;
        if(graph.getErrorMessage() != null){
            errorMessage = graph.getErrorMessage();
        }
        else{
            errorMessage = "No error loading graph.";
        }
        assertEquals("Edge weights cannot be negative.", errorMessage);
    }

    /**
     * Test for loading a graph file with a completely wrong format.
     */
    @Test
    @Order(35)
    void loadInvalidFile(){
        IGraph graph= createTestGraph("dev/GraphFilesForTesting/InvalidFileFormat.txt");
        String errorMessage;
        if(graph.getErrorMessage() != null){
            errorMessage = graph.getErrorMessage();
        }
        else{
            errorMessage = "No error loading graph.";
        }
        assertEquals("Invalid file format provided.", errorMessage);
    }

    /**
     * Test for loading a graph file with no end node but explore all selected.
     */
    @Test
    @Order(40)
    void loadNoEndNodeFilePathfinding(){
        IGraph graph= createTestGraph("dev/GraphFilesForTesting/NoEndNodeFilePathfinding.txt");
        String errorMessage;
        if(graph.getErrorMessage() != null){
            errorMessage = graph.getErrorMessage();
        }
        else{
            errorMessage = "No error loading graph.";
        }
        assertEquals("Missing line: No end node provided for pathfinding.", errorMessage);
    }

    /**
     * Test for loading a graph file with no indication if the graph is directed or not.
     */
    @Test
    @Order(45)
    void loadNoIndicationOfDirection(){
        IGraph graph= createTestGraph("dev/GraphFilesForTesting/NoIndicationOfDirectionFile.txt");
        String errorMessage;
        if(graph.getErrorMessage() != null){
            errorMessage = graph.getErrorMessage();
        }
        else{
            errorMessage = "No error loading graph.";
        }
        assertEquals("Missing line: No indication of whether the graph is directed or not.", errorMessage);
    }

    /**
     * Test for loading a graph file with no start node.
     */
    @Test
    @Order(50)
    void loadNoStartNode(){
        IGraph graph= createTestGraph("dev/GraphFilesForTesting/NoStartNodeFile.txt");
        String errorMessage;
        if(graph.getErrorMessage() != null){
            errorMessage = graph.getErrorMessage();
        }
        else{
            errorMessage = "No error loading graph.";
        }
        assertEquals("Missing line: No indication of start node.", errorMessage);
    }

    /**
     * Test for loading a graph file with a start node that has not been added to the graph previously.
     */
    @Test
    @Order(55)
    void loadInvalidStartNode(){
        IGraph graph= createTestGraph("dev/GraphFilesForTesting/InvalidStartNode.txt");
        String errorMessage;
        if(graph.getErrorMessage() != null){
            errorMessage = graph.getErrorMessage();
        }
        else{
            errorMessage = "No error loading graph.";
        }
        assertEquals("Invalid start node provided.", errorMessage);
    }

    /**
     * Test for loading a graph file with an end node that has not been added to the graph previously.
     */
    @Test
    @Order(60)
    void loadInvalidEndNode(){
        IGraph graph= createTestGraph("dev/GraphFilesForTesting/InvalidEndNode.txt");
        String errorMessage;
        if(graph.getErrorMessage() != null){
            errorMessage = graph.getErrorMessage();
        }
        else{
            errorMessage = "No error loading graph.";
        }
        assertEquals("Invalid end node provided.", errorMessage);
    }

    /**
     * Test for loading a graph file with a wrong formatted indication of whether the graph is directed or not.
     */
    @Test
    @Order(65)
    void loadInvalidDirectionIndication(){
        IGraph graph= createTestGraph("dev/GraphFilesForTesting/InvalidDirectionIndication.txt");
        String errorMessage;
        if(graph.getErrorMessage() != null){
            errorMessage = graph.getErrorMessage();
        }
        else{
            errorMessage = "No error loading graph.";
        }
        assertEquals("Invalid file format provided, no indication whether the graph is directed or not.", errorMessage);
    }



}
