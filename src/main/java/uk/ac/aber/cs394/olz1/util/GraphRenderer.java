package uk.ac.aber.cs394.olz1.util;


import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import uk.ac.aber.cs394.olz1.model.implementation.Graph;
import uk.ac.aber.cs394.olz1.model.interfaces.IEdge;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GraphRenderer {
    IGraph graph = new Graph();
    List<INode> nodes;
    List<IEdge> edges;
    Map<IEdge, Line> edgeLines = new HashMap<>();
    Map<INode, Circle> nodeCircles = new HashMap<>();


    public void renderGraph(Pane graphPane, IGraph graph, Pane textPane){
        graphPane.getChildren().clear();
        nodes = new ArrayList<>(graph.getNodes());
        edges = new ArrayList<>(graph.getEdges());
        for(IEdge edge: edges){
            Line line = new Line();
            line.setStartX(edge.getSource().getX());
            line.setStartY(edge.getSource().getY());
            line.setEndX(edge.getTarget().getX());
            line.setEndY(edge.getTarget().getY());
            edgeLines.put(edge, line);
            graphPane.getChildren().add(line);
        }
        for(INode node: nodes){
            Text text = new Text();
            Circle circle = new Circle(node.getX(), node.getY(), 20);
            text.setText(node.getId());
            text.setX(circle.getCenterX() - 3);
            text.setY(circle.getCenterY() + 3);
            text.setFill(Color.BLACK);
            circle.setFill(Color.WHITE);
            circle.setStroke(Color.BLACK);
            nodeCircles.put(node, circle);
            graphPane.getChildren().add(circle);
            graphPane.getChildren().add(text);
        }
    }

    public void markCurrentNode(INode node){
        Circle circle = nodeCircles.get(node);
        circle.setStroke(Color.DARKGREEN);
        circle.setFill(Color.LIGHTGREEN);
    }

    public void markCurrentEdge(IEdge edge){
        Line line = edgeLines.get(edge);
        line.setStroke(Color.DARKGREEN);
    }

    public void unMarkNode(INode node){
        Circle circle = nodeCircles.get(node);
        circle.setStroke(Color.BLACK);
        circle.setFill(Color.WHITE);
    }

    public void unMarkEdge(IEdge edge){
        Line line = edgeLines.get(edge);
        line.setStroke(Color.BLACK);
    }

    public void highlightPossibleNode(INode node){
        Circle circle = nodeCircles.get(node);
        circle.setStroke(Color.YELLOW);
        circle.setFill(Color.YELLOWGREEN);
    }
}
