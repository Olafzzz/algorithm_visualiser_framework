package uk.ac.aber.cs394.olz1.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.layout.Pane;
import javafx.stage.FileChooser;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;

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

    private ObservableList<String> algorithmSelectList = FXCollections.observableArrayList("BFS","DFS","Dijkstra"); //List of all algorithms a user can select

    private IGraph graph;

    @FXML
    public void initialize(){
        algorithmSelectButton.setValue("Select Algorithm");
        algorithmSelectButton.setItems(algorithmSelectList);
    }


}
