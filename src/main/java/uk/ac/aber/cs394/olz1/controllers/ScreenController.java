package uk.ac.aber.cs394.olz1.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.layout.Pane;
import javafx.stage.FileChooser;
import uk.ac.aber.cs394.olz1.model.implementation.BFSImplementation;
import uk.ac.aber.cs394.olz1.model.implementation.Graph;
import uk.ac.aber.cs394.olz1.model.implementation.TraversalStep;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.TypeOfStep;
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
            hasGraphLoaded = true;
        }
    }

    public void startVisualiser(){
        if(algorithmSelectButton.getValue().equals("BFS") && hasGraphLoaded){
            bfs.start(graph,graph.getStartNode(),graph.getEndNode());
            loadGraphButton.setDisable(true);
            startButton.setDisable(true);
            algorithmSelectButton.setDisable(true);
            nextStepButton.setDisable(false);
        }
    }

    public void nextStep(){
        TraversalStep step = bfs.nextStep();
        System.out.println(step.getMessage());
        if(step.getType() == TypeOfStep.FINISH){
            loadGraphButton.setDisable(false);
            startButton.setDisable(false);
            algorithmSelectButton.setDisable(false);
            nextStepButton.setDisable(true);
        }
    }

    public void quit(){
        javafx.application.Platform.exit();
    }



}
