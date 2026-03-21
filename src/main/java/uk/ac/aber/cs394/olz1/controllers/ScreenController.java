package uk.ac.aber.cs394.olz1.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import uk.ac.aber.cs394.olz1.model.implementation.BFSImplementation;
import uk.ac.aber.cs394.olz1.model.implementation.Graph;
import uk.ac.aber.cs394.olz1.model.implementation.TraversalStep;
import uk.ac.aber.cs394.olz1.model.interfaces.IEdge;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;
import uk.ac.aber.cs394.olz1.model.interfaces.TypeOfStep;
import uk.ac.aber.cs394.olz1.util.GraphRenderer;
import uk.ac.aber.cs394.olz1.util.GraphTextLoader;

import java.io.File;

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
    private Pane textPane; //A pane for the node id text and weight text
    @FXML
    private Pane textDisplayPane; //A pane where the steps are displayed in text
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

    private boolean hasGraphLoaded = false;

    private GraphRenderer graphRenderer = new GraphRenderer();

    private Text stepMessage = new Text();

    private INode previousNode;

    private IEdge previousEdge;

    private INode highlightedNode;

    private Text errorMessage = new Text();

    @FXML
    public void initialize(){
        algorithmSelectButton.setValue("Select Algorithm");
        algorithmSelectButton.setItems(algorithmSelectList);
        nextStepButton.setDisable(true);
    }

    public void loadGraph(){
        GraphTextLoader graphLoader = new GraphTextLoader();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Graph text file");
        File graphFile = fileChooser.showOpenDialog(null);
        if(graphFile != null){
            graph = graphLoader.LoadGraph(graphFile.getAbsolutePath());
            graphRenderer.renderGraph(graphPane, graph, textPane);
            hasGraphLoaded = true;

        }
    }

    public void startVisualiser(){
        errorMessage.setX(5);
        errorMessage.setY(25);
        errorMessage.setStyle("-fx-font-size: 18 arial");
        stepMessage.setX(5);
        stepMessage.setY(25);
        stepMessage.setStyle("-fx-font-size: 18 arial");

        if(!hasGraphLoaded){
            errorMessage.setText("Please load an appropriate graph file!");
            textDisplayPane.getChildren().add(errorMessage);
        }
        if(algorithmSelectButton.getValue().equals("Select Algorithm")){
            errorMessage.setText("Please select an algorithm!");
            textDisplayPane.getChildren().add(errorMessage);
        }

        textDisplayPane.getChildren().remove(errorMessage);

        if(algorithmSelectButton.getValue().equals("BFS")){
            stepMessage.setText("BFS visualisation initialised!");
            if(previousNode != null){
                graphRenderer.unMarkNode(previousNode);
            }

            bfs.start(graph,graph.getStartNode(),graph.getEndNode());

            loadGraphButton.setDisable(true);
            startButton.setDisable(true);
            algorithmSelectButton.setDisable(true);
            nextStepButton.setDisable(false);

            textDisplayPane.getChildren().add(stepMessage);
        }
    }

    public void nextStep(){
        TraversalStep step = bfs.nextStep();
        TypeOfStep stepType = step.getType();


        switch(stepType){
            case TypeOfStep.START:
                graphRenderer.markCurrentNode(step.getCurrent());
                stepMessage.setText(step.getMessage());
                previousNode = step.getCurrent();

                textDisplayPane.getChildren().add(stepMessage);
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

                stepMessage.setText(step.getMessage());
                textDisplayPane.getChildren().add(stepMessage);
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

                stepMessage.setText(step.getMessage());
                textDisplayPane.getChildren().add(stepMessage);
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

                stepMessage.setText(step.getMessage());
                textDisplayPane.getChildren().add(stepMessage);
                break;
        }

    }

    public void quit(){
        javafx.application.Platform.exit();
    }



}
