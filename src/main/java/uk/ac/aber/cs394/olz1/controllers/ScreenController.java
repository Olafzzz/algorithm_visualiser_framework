package uk.ac.aber.cs394.olz1.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import uk.ac.aber.cs394.olz1.model.implementation.BFSImplementation;
import uk.ac.aber.cs394.olz1.model.implementation.DFSImplementation;
import uk.ac.aber.cs394.olz1.model.implementation.Graph;
import uk.ac.aber.cs394.olz1.model.implementation.TraversalStep;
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

    private ObservableList<String> algorithmSelectList = FXCollections.observableArrayList("BFS","DFS","Dijkstra"); //List of all algorithms a user can select

    private IGraph graph = new Graph();

    private BFSImplementation bfs = new BFSImplementation();

    private DFSImplementation dfs = new DFSImplementation();

    private boolean hasGraphLoaded = false;

    private GraphRenderer graphRenderer = new GraphRenderer();

    private Text stepMessage = new Text();

    private INode previousNode;

    private IEdge previousEdge;

    private INode highlightedNode;

    private Text errorMessage = new Text();

    private Text dataStructure = new Text();

    private Text typeOfStructure = new Text();

    private Text finishedPathLabel = new Text();

    private Text finishedPath = new Text();

    private File graphFile;

    private TraversalStep step;

    private String selectedAlgorithm;

    private TypeOfStep stepType;

    private ArrayList<INode> markedNodes = new ArrayList<>();
    private ArrayList<IEdge> markedEdges = new ArrayList<>();

    @FXML
    public void initialize(){
        algorithmSelectButton.setValue("Select Algorithm");
        algorithmSelectButton.setItems(algorithmSelectList);
        nextStepButton.setDisable(true);

        finishedPathLabel.setText("Finished Path:");
        finishedPathLabel.setX(5);
        finishedPathLabel.setY(20);
        finishedPathLabel.setStyle("-fx-font-size: 14 arial");
        finishedPath.setX(5);
        finishedPath.setY(40);
        finishedPath.setStyle("-fx-font-size: 14 arial");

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
        finishedPathPane.getChildren().add(finishedPathLabel);
        finishedPathPane.getChildren().add(finishedPath);
    }

    public void loadGraph(){
        if(graphFile!=null){
            graphFile = null;
            graph = null;
            hasGraphLoaded = false;
            stepMessage.setText("");
            graphPane.getChildren().clear();
        }
        GraphTextLoader graphLoader = new GraphTextLoader();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Graph text file");
        graphFile = fileChooser.showOpenDialog(null);
        if(graphFile != null){
            graph = graphLoader.LoadGraph(graphFile.getAbsolutePath());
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

        if(!hasGraphLoaded){
            errorMessage.setText("Please load an appropriate graph file!");

        }
        else{
            errorMessage.setText("");
            switch(algorithmSelectButton.getValue()){
                case "BFS":
                    selectedAlgorithm = "BFS";
                    typeOfStructure.setText("Queue:");
                    stepMessage.setText("BFS visualisation initialised!");
                    bfs.start(graph,graph.getStartNode(),graph.getEndNode());
                    if(previousNode != null){
                        graphRenderer.unMarkNode(previousNode);
                    }
                    loadGraphButton.setDisable(true);
                    startButton.setDisable(true);
                    algorithmSelectButton.setDisable(true);
                    nextStepButton.setDisable(false);
                    break;

                case "DFS" :
                    selectedAlgorithm = "DFS";
                    typeOfStructure.setText("Stack:");
                    stepMessage.setText("DFS visualisation initialised!");
                    dfs.start(graph,graph.getStartNode(),graph.getEndNode());
                    if(previousNode != null){
                        graphRenderer.unMarkNode(previousNode);
                    }
                    loadGraphButton.setDisable(true);
                    startButton.setDisable(true);
                    algorithmSelectButton.setDisable(true);
                    nextStepButton.setDisable(false);
                    break;

                case "Dijkstra":
                    selectedAlgorithm = "Dijkstra";
                    typeOfStructure.setText("Priority Queue:");
                    stepMessage.setText("Dijkstra visualisation initialised!");
                    break;

                case "Select Algorithm":
                    errorMessage.setText("Please select an algorithm!");
                    break;
            }


        }
    }

    public void nextStep(){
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
                break;
        }
        switch(stepType){
            case TypeOfStep.START:
                graphRenderer.markCurrentNode(step.getCurrent());
                stepMessage.setText(step.getMessage());
                previousNode = step.getCurrent();
                break;

            case TypeOfStep.CHECK_EDGE:
                if(previousEdge != null){
                    graphRenderer.unMarkEdge(previousEdge);
                }
                if(highlightedNode != null){
                    graphRenderer.unMarkNode(highlightedNode);
                }
                graphRenderer.markCurrentEdge(step.getEdge());
                highlightedNode = step.getTarget();
                graphRenderer.highlightPossibleNode(highlightedNode);
                previousEdge = step.getEdge();
                dataStructure.setText(step.getDataStructure());

                stepMessage.setText(step.getMessage());
                break;

            case TypeOfStep.VISIT:
                graphRenderer.unMarkNode(previousNode);
                if(previousEdge != null){
                    graphRenderer.unMarkEdge(previousEdge);
                }
                if(highlightedNode != null){
                    graphRenderer.unMarkNode(highlightedNode);
                }

                graphRenderer.markCurrentNode(step.getCurrent());
                previousNode = step.getCurrent();

                dataStructure.setText(step.getDataStructure());
                stepMessage.setText(step.getMessage());

                break;

            case TypeOfStep.FINISH:
                graphRenderer.unMarkNode(previousNode);
                if(previousEdge != null){
                    graphRenderer.unMarkEdge(previousEdge);
                }
                if(highlightedNode != null){
                    graphRenderer.unMarkNode(highlightedNode);
                }
                if(step.getCurrent() != null){
                    graphRenderer.markCurrentNode(step.getCurrent());
                    previousNode = step.getCurrent();
                }


                loadGraphButton.setDisable(false);
                startButton.setDisable(false);
                algorithmSelectButton.setDisable(false);
                nextStepButton.setDisable(true);

                dataStructure.setText(step.getDataStructure());
                stepMessage.setText(step.getMessage());
                if(step.getCurrent() != null){
                    finalPathRepresentation(step.getPath());
                }
                break;
        }

    }

    public void quit(){
        javafx.application.Platform.exit();
    }

    public void finalPathRepresentation(ArrayList<INode> childParentNodes){
        finishedPath.setText(childParentNodes.reversed().toString());
        for(int i = 0; i < childParentNodes.size(); i++){
            markedNodes.add(childParentNodes.get(i));
            if(i!=0){
                graphRenderer.markCurrentNode(childParentNodes.get(i));
            }
            if(childParentNodes.get(i) != graph.getStartNode()){
                IEdge currentEdge = graph.getEdge(childParentNodes.get(i+1), childParentNodes.get(i));
                graphRenderer.markCurrentEdge(currentEdge);
                markedEdges.add(currentEdge);
            }
        }
    }

}
