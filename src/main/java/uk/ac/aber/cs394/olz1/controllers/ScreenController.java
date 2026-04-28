package uk.ac.aber.cs394.olz1.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import uk.ac.aber.cs394.olz1.model.implementation.*;
import uk.ac.aber.cs394.olz1.model.interfaces.IEdge;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;
import uk.ac.aber.cs394.olz1.model.interfaces.TypeOfStep;
import uk.ac.aber.cs394.olz1.util.GraphRenderer;
import uk.ac.aber.cs394.olz1.util.GraphTextLoader;

import java.io.File;
import java.util.ArrayList;

/**
 * Class that will be used to control the UI items.
 * When a file is loaded in nodes and edges will be created in the largest pane.
 * User will be able to drop down the algorithm select menu and select from it.
 * The start button will initialise the algorithm.
 * The next step button will allow the user to step through the algorithm.
 */
public class ScreenController {
    @FXML
    private Pane graphPane; //A pane for the graph traversal visualisation
    @FXML
    private Pane textDisplayPane; //A pane where the steps are displayed in text
    @FXML
    private Pane dataStrucutrePane;
    @FXML
    private Pane finishedPathPane;
    @FXML
    private ChoiceBox<String> algorithmSelectButton;    //Choice box containing all algorithm choices
    @FXML
    private Button loadGraphButton;
    @FXML
    private Button startButton;
    @FXML
    private Button nextStepButton;
    @FXML
    private ChoiceBox<String> algorithmModeButton;  //Choice box containing mode choices

    private final ObservableList<String> algorithmSelectList = FXCollections.observableArrayList("BFS","DFS","Dijkstra"); //List of all algorithms a user can select

    private final ObservableList<String> algorithmModeList = FXCollections.observableArrayList("Pathfinding","Explore All"); //List of mode for algorithms a user can select

    private IGraph graph = new Graph();

    private final GraphRenderer graphRenderer = new GraphRenderer();

    private final BFSImplementation bfs = new BFSImplementation();

    private final DFSImplementation dfs = new DFSImplementation();

    private final DijkstraImplementation dijkstra = new DijkstraImplementation();

    private boolean hasGraphLoaded = false;

    private boolean isModeSelected = false;

    private INode previousNode;

    private IEdge previousEdge;

    private INode highlightedNode;

    private File graphFile;

    private TraversalStep step;

    private String selectedAlgorithm;

    private TypeOfStep stepType;

    private final Text stepMessage = new Text();
    private final Text errorMessage = new Text();
    private final Text dataStructure = new Text();
    private final Text typeOfStructure = new Text();
    private final Text finishedPathLabel = new Text();
    private final Text finishedPath = new Text();
    private final Text visitedNodesLabel = new Text();
    private final Text visitedNodes = new Text();

    private final ArrayList<INode> markedNodes = new ArrayList<>();
    private final ArrayList<IEdge> markedEdges = new ArrayList<>();

    /**
     * initialise method sets the algorithm drop down menu, disables next step on start up, adds all necessary text
     * to the scene as well as sets its font size and style.
     */
    @FXML
    public void initialize(){
        //Set values for the choice box buttons
        algorithmSelectButton.setValue("Select Algorithm");
        algorithmSelectButton.setItems(algorithmSelectList);
        nextStepButton.setDisable(true);

        algorithmModeButton.setValue("Select Traversal Mode");
        algorithmModeButton.setItems(algorithmModeList);

        //Edit and Add labels and text to the scene
        finishedPathLabel.setX(5);
        finishedPathLabel.setY(20);
        finishedPathLabel.setStyle("-fx-font-size: 14 arial");
        finishedPath.setX(5);
        finishedPath.setY(40);
        finishedPath.setStyle("-fx-font-size: 14 arial");

        visitedNodesLabel.setX(5);
        visitedNodesLabel.setY(60);
        visitedNodesLabel.setStyle("-fx-font-size: 14 arial");
        visitedNodes.setX(5);
        visitedNodes.setY(80);
        visitedNodes.setStyle("-fx-font-size: 14 arial");

        errorMessage.setX(5);
        errorMessage.setY(25);
        errorMessage.setStyle("-fx-font-size: 18 arial");
        stepMessage.setX(5);
        stepMessage.setY(25);
        stepMessage.setStyle("-fx-font-size: 18 arial");

        typeOfStructure.setX(5);
        typeOfStructure.setY(20);
        typeOfStructure.setStyle("-fx-font-size: 14 arial");
        dataStructure.setX(5);
        dataStructure.setY(40);
        dataStructure.setStyle("-fx-font-size: 14 arial");

        textDisplayPane.getChildren().add(stepMessage);
        textDisplayPane.getChildren().add(errorMessage);
        dataStrucutrePane.getChildren().add(typeOfStructure);
        dataStrucutrePane.getChildren().add(dataStructure);
        dataStrucutrePane.getChildren().add(visitedNodesLabel);
        dataStrucutrePane.getChildren().add(visitedNodes);
        finishedPathPane.getChildren().add(finishedPathLabel);
        finishedPathPane.getChildren().add(finishedPath);
    }

    /**
     * loadGraph() method is used to allow the user to browse file explorer and choose the text file containing the graph,
     * checks if no errors have happened during loading and either renders the graph or displays the error message.
     * Checks if a graph file has previously been loaded and if so clears everything ready for a new input.
     * Used with the loadGraph button.
     */
    public void loadGraph(){
        //Resets everything if another graph is being loaded.
        if(graphFile!=null){
            graphFile = null;
            graph = null;
            hasGraphLoaded = false;
            stepMessage.setText("");
            graphPane.getChildren().clear();
        }
        //Prompts the user to selects a file.
        GraphTextLoader graphLoader = new GraphTextLoader();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Graph text file");
        graphFile = fileChooser.showOpenDialog(null);
        //Get path of file and load graph + check if no error message
        if(graphFile != null){
            graph = graphLoader.LoadGraph(graphFile.getAbsolutePath());
            //Display error message if there is one otherwise render the graph.
            if(graph.getErrorMessage()!=null){
                errorMessage.setText(graph.getErrorMessage());
            }
            else{
                graphRenderer.renderGraph(graphPane, graph);
                hasGraphLoaded = true;
                errorMessage.setText("");
            }
        }
    }

    /**
     * Method to start the visualiser when the start button is pressed. Handles checking which algorithm is selected
     * and if the graph has been loaded.
     */
    public void startVisualiser(){

        //Resets any changes made if user wants to run the algorithm through again
        for(INode node: markedNodes){
            graphRenderer.unMarkNode(node);
        }
        for(IEdge edge: markedEdges){
            graphRenderer.unMarkEdge(edge);
        }
        dataStructure.setText("");
        finishedPath.setText("");
        visitedNodes.setText("");

        previousEdge = null;
        previousNode = null;

        //Check what traversal mode has been selected and update graph value
        if(algorithmModeButton.getValue().equals("Select Traversal Mode")){
            isModeSelected = false;
        }
        else if(algorithmModeButton.getValue().equals("Pathfinding")){
            graph.setExploreAll(false);
            isModeSelected = true;

        }
        else if(algorithmModeButton.getValue().equals("Explore All")){
            graph.setExploreAll(true);
            isModeSelected = true;
        }

        //If the graph has not been loaded display error message
        if(!hasGraphLoaded){
            errorMessage.setText("Please load an appropriate graph file!");
        }
        else if(!isModeSelected){
            errorMessage.setText("Please select traversal mode!");
        }
        else if(algorithmModeButton.getValue().equals("Pathfinding") && graph.getEndNode() == null){
            errorMessage.setText("");
            stepMessage.setText("");
            errorMessage.setText("Please provide a graph with an end goal for pathfinding.");
        }
        else{
            //Reset error message in case it has been previously set.
            errorMessage.setText("");
            //Switch statement with the cases getting the value of drop down menu.
            switch(algorithmSelectButton.getValue()){
                //For BFS use a queue data structure visualiser, start bfs on the graph and unmark any nodes just in case.
                //Disable every button except next step and quit during the traversal.
                //removeWeights removes the display of the weights of the edges as bfs and dfs won't use them.
                case "BFS":
                    selectedAlgorithm = "BFS";
                    finishedPathLabel.setText("Shortest Path Found:");
                    typeOfStructure.setText("Queue:");
                    visitedNodesLabel.setText("Visited Nodes:");
                    stepMessage.setText("BFS visualisation initialised!");
                    bfs.start(graph,graph.getStartNode(),graph.getEndNode());
                    if(previousNode != null){
                        graphRenderer.unMarkNode(previousNode);
                    }
                    graphRenderer.removeWeight(graphPane);
                    loadGraphButton.setDisable(true);
                    startButton.setDisable(true);
                    algorithmSelectButton.setDisable(true);
                    algorithmModeButton.setDisable(true);
                    nextStepButton.setDisable(false);
                    break;
                //For DFS use a stack data structure visualiser, start dfs on the graph and unmark any nodes just in case.
                //Disable every button except next step and quit during the traversal.
                //removeWeights displays the weights of the edges as bfs and dfs won't use them.
                case "DFS" :
                    selectedAlgorithm = "DFS";
                    finishedPathLabel.setText("A Path Found:");
                    typeOfStructure.setText("Stack:");
                    visitedNodesLabel.setText("Visited Nodes:");
                    stepMessage.setText("DFS visualisation initialised!");
                    dfs.start(graph,graph.getStartNode(),graph.getEndNode());
                    if(previousNode != null){
                        graphRenderer.unMarkNode(previousNode);
                    }
                    graphRenderer.removeWeight(graphPane);
                    loadGraphButton.setDisable(true);
                    startButton.setDisable(true);
                    algorithmSelectButton.setDisable(true);
                    algorithmModeButton.setDisable(true);
                    nextStepButton.setDisable(false);
                    break;
                //For Dijkstra use a Priority Queue data structure visualiser, start Dijkstra on the graph and unmark any nodes just in case.
                //Disable every button except next step and quit during the traversal.
                //addWeights displays the weights of the edges.
                case "Dijkstra":
                    selectedAlgorithm = "Dijkstra";
                    finishedPathLabel.setText("Shortest Path Found:");
                    typeOfStructure.setText("Priority Queue:");
                    visitedNodesLabel.setText("Visited Nodes:");
                    stepMessage.setText("Dijkstra visualisation initialised!");
                    dijkstra.start(graph,graph.getStartNode(),graph.getEndNode());
                    if(previousNode != null){
                        graphRenderer.unMarkNode(previousNode);
                    }
                    graphRenderer.addWeights(graphPane, graph);
                    loadGraphButton.setDisable(true);
                    startButton.setDisable(true);
                    algorithmSelectButton.setDisable(true);
                    algorithmModeButton.setDisable(true);
                    nextStepButton.setDisable(false);
                    break;
                //If the user tries to start without selecting the algorithm throw an error message telling them to
                //select an algorithm.
                case "Select Algorithm":
                    errorMessage.setText("Please select an algorithm!");
                    break;
            }


        }
    }

    /**
     * Method that handles the next step click through by stepping through an algorithm, implementation is quite general
     * and counts on steps being returned by the algorithm itself.
     */
    public void nextStep(){
        //Checks with algorithm has been selected and sets the step to that of that algorithm
        //Gets the type of the step from the step itself.
        switch(selectedAlgorithm){
            case "BFS":
                step = bfs.nextStep();
                stepType = step.getType();
                break;
            case "DFS":
                step = dfs.nextStep();
                stepType = step.getType();
                break;
            case "Dijkstra":
                step = dijkstra.nextStep();
                stepType = step.getType();
                break;
        }
        //Checks what kind of step has been returned by the algorithm.
        switch(stepType){
            //Start gets current node and returns the start message, sets the previous node to the current node.
            case TypeOfStep.START:
                if(graph.exploreAllCheck()){
                    finishedPath.setText("Only available for Pathfinding.");
                }
                graphRenderer.markCurrentNode(step.getCurrent());
                if(!graph.exploreAllCheck()){
                    stepMessage.setText(step.getMessage());
                }
                else{
                    stepMessage.setText("Exploring all nodes: Starting at node " + step.getCurrent().getId());
                }
                visitedNodes.setText(step.getVisitedNodes().toString());
                previousNode = step.getCurrent();
                break;
            //Check edge step unmarks previous edges and nodes and marks the neighbour node that is possible to visit as
            //well as the edge to that node. Updates the data structure visualization as nodes will be added.
            //Also returns the message of current step.
            case TypeOfStep.CHECK_EDGE:
                if(previousEdge != null){
                    graphRenderer.unMarkEdge(previousEdge);
                    //Needs to highlight the edge going the opposite way if the graph is not directed this is seen throughout the code.
                    if(!graph.isDirected() && (graph.getEdge(previousEdge.getTarget(),previousEdge.getSource()) != null)){
                        graphRenderer.unMarkEdge(graph.getEdge(previousEdge.getTarget(),previousEdge.getSource()));
                    }
                }
                if(highlightedNode != null){
                    graphRenderer.unMarkNode(highlightedNode);
                }
                //Marks the edge both directions if the graph is undirected.
                graphRenderer.markCurrentEdge(step.getEdge());
                if(!graph.isDirected() && (graph.getEdge(step.getEdge().getTarget(),step.getEdge().getSource()) != null)){
                    graphRenderer.markCurrentEdge(graph.getEdge(step.getEdge().getTarget(),step.getEdge().getSource()));
                }
                highlightedNode = step.getTarget();
                graphRenderer.markCurrentNode(step.getCurrent());
                graphRenderer.highlightPossibleNode(highlightedNode);
                previousEdge = step.getEdge();
                dataStructure.setText(step.getDataStructure());
                visitedNodes.setText(step.getVisitedNodes().toString());

                stepMessage.setText(step.getMessage());
                break;
            //Visit step unmarks previous nodes and edges, marks the current node to symbolise which one the algorithm
            //is at. Update data structure text and the step message.
            case TypeOfStep.VISIT:
                graphRenderer.unMarkNode(previousNode);
                if(previousEdge != null){
                    graphRenderer.unMarkEdge(previousEdge);
                    if(graph.getEdge(previousEdge.getTarget(),previousEdge.getSource()) != null){
                        graphRenderer.unMarkEdge(graph.getEdge(previousEdge.getTarget(),previousEdge.getSource()));
                    }
                }
                if(highlightedNode != null){
                    graphRenderer.unMarkNode(highlightedNode);
                }

                graphRenderer.markCurrentNode(step.getCurrent());
                previousNode = step.getCurrent();

                dataStructure.setText(step.getDataStructure());
                stepMessage.setText(step.getMessage());
                visitedNodes.setText(step.getVisitedNodes().toString());

                break;
            //Used for Dijkstra only to showcase the updating of distance and parent between nodes.
            case TypeOfStep.RELAX_EDGE:
                if(previousEdge != null){
                    graphRenderer.unMarkEdge(previousEdge);
                    if(!graph.isDirected() && (graph.getEdge(previousEdge.getTarget(),previousEdge.getSource()) != null)){
                        graphRenderer.unMarkEdge(graph.getEdge(previousEdge.getTarget(),previousEdge.getSource()));
                    }
                }
                if(highlightedNode != null){
                    graphRenderer.unMarkNode(highlightedNode);
                }
                graphRenderer.markCurrentEdge(step.getEdge());
                if(!graph.isDirected() && (graph.getEdge(step.getEdge().getTarget(),step.getEdge().getSource()) != null)){
                    graphRenderer.markCurrentEdge(graph.getEdge(step.getEdge().getTarget(),step.getEdge().getSource()));
                }
                highlightedNode = step.getTarget();
                graphRenderer.markCurrentNode(step.getCurrent());
                graphRenderer.highlightPossibleNode(highlightedNode);
                previousEdge = step.getEdge();
                dataStructure.setText(step.getDataStructure());
                visitedNodes.setText(step.getVisitedNodes().toString());
                stepMessage.setText(step.getMessage());
                break;
            //Used to show that there is no update happening to the node whether that is the node not being visited as it already has been
            //or that the distance is not updated.
            case TypeOfStep.NO_UPDATE:
                graphRenderer.unMarkNode(previousNode);
                if(previousEdge != null){
                    graphRenderer.unMarkEdge(previousEdge);
                    if(!graph.isDirected() && (graph.getEdge(previousEdge.getTarget(),previousEdge.getSource()) != null)){
                        graphRenderer.unMarkEdge(graph.getEdge(previousEdge.getTarget(),previousEdge.getSource()));
                    }
                }
                if(highlightedNode != null){
                    graphRenderer.unMarkNode(highlightedNode);
                }
                graphRenderer.markNoUpdateEdge(step.getEdge());
                if(!graph.isDirected() && (graph.getEdge(step.getEdge().getTarget(),step.getEdge().getSource()) != null)){
                    graphRenderer.markNoUpdateEdge(graph.getEdge(step.getEdge().getTarget(),step.getEdge().getSource()));
                }
                graphRenderer.markCurrentNode(step.getCurrent());
                previousNode = step.getCurrent();
                previousEdge = step.getEdge();
                highlightedNode = step.getTarget();
                graphRenderer.markNoUpdateNode(highlightedNode);
                stepMessage.setText(step.getMessage());
                break;
            //Finish step unmarks all previous nodes and edges, highlights current node, enables all buttons.
            //If the final node has been reached or all connected nodes have been explored highlight the path from start to finish.
            case TypeOfStep.FINISH:
                graphRenderer.unMarkNode(previousNode);
                if(previousEdge != null){
                    graphRenderer.unMarkEdge(previousEdge);
                    if(graph.getEdge(previousEdge.getTarget(),previousEdge.getSource()) != null){
                        graphRenderer.unMarkEdge(graph.getEdge(previousEdge.getTarget(),previousEdge.getSource()));
                    }
                }
                if(highlightedNode != null){
                    graphRenderer.unMarkNode(highlightedNode);
                }
                if(step.getCurrent() != null){
                    graphRenderer.markCurrentNode(step.getCurrent());
                    previousNode = step.getCurrent();
                }

                //Reset all buttons to original state
                loadGraphButton.setDisable(false);
                startButton.setDisable(false);
                algorithmSelectButton.setDisable(false);
                algorithmModeButton.setDisable(false);
                nextStepButton.setDisable(true);

                dataStructure.setText(step.getDataStructure());
                stepMessage.setText(step.getMessage());
                visitedNodes.setText(step.getVisitedNodes().toString());
                //If the path is complete return the pathfinding path
                if(step.getCurrent() != null && !graph.exploreAllCheck()){
                    finalPathRepresentation(step.getPath());
                }
                //If the graph has the explore all mode selected then return the path to all visited nodes.
                if(step.getCurrent() != null && graph.exploreAllCheck()){
                    fullTraversalRepresentation(step.getVisitedNodes());
                }
                break;
        }

    }

    /**
     * Method that quits the application if the quit button is pressed.
     */
    public void quit(){
        javafx.application.Platform.exit();
    }

    /**
     * Method that highlights the final path of nodes and edges to get from start node to finish.
     * @param childParentNodes is the arraylist that represent the final path in order of end node to start node.
     */
    public void finalPathRepresentation(ArrayList<INode> childParentNodes){
        //Reverse the order of the path from finish to end only for the "Finished Path" section
        finishedPath.setText(childParentNodes.reversed().toString());
        for(int i = 0; i < childParentNodes.size(); i++){
            //End node is already marked so we only add it to marked nodes.
            markedNodes.add(childParentNodes.get(i));
            if(i!=0){
                graphRenderer.markCurrentNode(childParentNodes.get(i));
            }
            //Check if the current node is not the start node as the start node won't have an edge leading to it.
            if(childParentNodes.get(i) != graph.getStartNode()){
                //Get the edge and mark it then check if it has a reverse edge for undirected graphs which then is also marked
                IEdge currentEdge = graph.getEdge(childParentNodes.get(i+1), childParentNodes.get(i));
                graphRenderer.markCurrentEdge(currentEdge);
                markedEdges.add(currentEdge);
                if(graph.getEdge(currentEdge.getTarget(),currentEdge.getSource()) != null){
                    graphRenderer.markCurrentEdge(graph.getEdge(currentEdge.getTarget(),currentEdge.getSource()));
                    IEdge reverseCurrentEdge = graph.getEdge(currentEdge.getTarget(),currentEdge.getSource());
                    markedEdges.add(reverseCurrentEdge);
                }

            }
        }
    }

    /**
     * Method used to highlight all visited edges and nodes for the explore all mode of the graph.
     * @param allVisitedNodes is an arraylist of all nodes that have been explored.
     */
    public void fullTraversalRepresentation(ArrayList<INode> allVisitedNodes){
        //Mark every single visited node.
        for(INode node: allVisitedNodes){
            if(node.isVisited()){
                graphRenderer.markCurrentNode(node);
                markedNodes.add(node);
            }
            //If the current node does not have a parent meaning it is not the start node.
            if(node.getParent() != null){
                //Mark the edges and reverse edges if they exist.
                graphRenderer.markCurrentEdge(graph.getEdge(node.getParent(),node));
                markedEdges.add(graph.getEdge(node.getParent(),node));
                if(graph.getEdge(node, node.getParent()) != null){
                    graphRenderer.markCurrentEdge(graph.getEdge(node, node.getParent()));
                    markedEdges.add(graph.getEdge(node,node.getParent()));
                }
            }
        }
    }
}
