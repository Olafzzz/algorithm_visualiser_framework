package uk.ac.aber.cs394.olz1.util;


import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import uk.ac.aber.cs394.olz1.model.interfaces.IEdge;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Class that contains methods in order to render and build the graph by using javafx
 * The fields of the class are a list of nodes and edges that need to be stored to keep track of them and
 * a map of edges to lines as well as nodes to circles in order to have a direct reference to each circle by referencing
 * the node and the same goes for edges and lines.
 */
public class GraphRenderer {
    List<INode> nodes;
    List<IEdge> edges;
    Map<IEdge, Line> edgeLines = new HashMap<>();
    Map<INode, Circle> nodeCircles = new HashMap<>();
    ArrayList<Text> listOfWeights = new ArrayList<>();


    /**
     * Method that renders the graph onto the graph pane by the use of circles and lines as well as text on top of the
     * circles to represent the node ID.
     * @param graphPane is the pane where the graph is going to be displayed.
     * @param graph is the graph that has the nodes and edges rendered from.
     */
    public void renderGraph(Pane graphPane, IGraph graph){
        graphPane.getChildren().clear();
        nodes = new ArrayList<>(graph.getNodes());
        edges = new ArrayList<>(graph.getEdges());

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
        for(IEdge edge: edges){
            drawEdge(edge, graphPane, graph.isDirected());
        }
    }

    /**
     * Changes the colour of the circle to reference the node being marked. This symbolises the current node.
     * @param node that needs to be marked.
     */
    public void markCurrentNode(INode node){
        Circle circle = nodeCircles.get(node);
        circle.setStroke(Color.DARKGREEN);
        circle.setFill(Color.LIGHTGREEN);
    }

    /**
     * Changes the colour of the line to reference the edge being marked. This symbolises the current edge.
     * @param edge that needs to be marked.
     */
    public void markCurrentEdge(IEdge edge){
        Line line = edgeLines.get(edge);
        line.setStroke(Color.DARKGREEN);
    }

    /**
     * Changes the colour of the circle back to black and white in order to symbolise the node no longer being marked.
     * @param node is the node that needs to be unmarked.
     */
    public void unMarkNode(INode node){
        Circle circle = nodeCircles.get(node);
        circle.setStroke(Color.BLACK);
        circle.setFill(Color.WHITE);
    }

    /**
     * Changes the colour of the line back to default in order to symbolise the edge no longer being marked.
     * @param edge is the edge that needs to be unmarked.
     */
    public void unMarkEdge(IEdge edge){
        Line line = edgeLines.get(edge);
        line.setStroke(Color.BLACK);
    }

    /**
     * Highlights the circle in yellow to symbolise the possible node to be visited.
     * @param node is the neighbour node that can be visited.
     */
    public void highlightPossibleNode(INode node){
        Circle circle = nodeCircles.get(node);
        circle.setStroke(Color.YELLOW);
        circle.setFill(Color.YELLOWGREEN);
    }

    /**
     * Marks the node that is not being updated for whatever reason like if a node has already been visited.
     * @param node is the node that needs to be marked.
     */
    public void markNoUpdateNode(INode node){
        Circle circle = nodeCircles.get(node);
        circle.setStroke(Color.RED);
        circle.setFill(Color.DARKRED);
    }

    /**
     * Marks the edge that leads to the node not being updated.
     * @param edge connected between current node and the target node that is not being updated.
     */
    public void markNoUpdateEdge(IEdge edge){
        Line line = edgeLines.get(edge);
        line.setStroke(Color.DARKRED);
    }

    /**
     * Visualises the weights of the edges.
     * @param graphPane the pane where the weights need to be rendered in.
     * @param graph the graph that is being visualised.
     */
    public void addWeights(Pane graphPane, IGraph graph){
        edges = new ArrayList<>(graph.getEdges());
        for(IEdge edge: edges){
            Text weight = new Text();
            weight.setText(String.valueOf(edge.getWeight()));
            weight.setX((edge.getTarget().getX() + edge.getSource().getX()) / 2 );
            weight.setY((edge.getTarget().getY() + edge.getSource().getY()) / 2 );
            listOfWeights.add(weight);
            graphPane.getChildren().add(weight);
        }
    }

    /**
     * Removes the visualisation of weights of the edges.
     * @param graphPane the pane where the graph is found.
     */
    public void removeWeight(Pane graphPane){
        for(Text weight : listOfWeights){
            graphPane.getChildren().remove(weight);
        }
    }

    /**
     * Method used to draw the edge lines between two nodes from edge points of each circle.
     * @param edge is the edge we want to draw.
     * @param graphPane is the pane where the line will be drawn in.
     * @param directed is the boolean that indicates if the graph is directed
     */
    public void drawEdge(IEdge edge, Pane graphPane, boolean directed){
        double x1 = edge.getSource().getX();
        double y1 = edge.getSource().getY();
        double x2 = edge.getTarget().getX();
        double y2 = edge.getTarget().getY();
        double radius = 20;
        //Work out the distance between both sets of co-ordinates using Pythagoras theorem.
        double distance = Math.sqrt(Math.pow((x2 - x1),2)+Math.pow((y2-y1),2));
        //Work out the unit vector for both x and y in order to get the direction of the line.
        double unitVX = (x2-x1)/distance;
        double unitVY = (y2-y1)/distance;
        //Calculate where the edge point lies for both circles by calculating the offset from the radius.
        double edgePointX1 = x1 + (radius * unitVX);
        double edgePointY1 = y1 + (radius * unitVY);
        double edgePointX2 = x2 - (radius * unitVX);
        double edgePointY2 = y2 - (radius * unitVY);
        //Draw a line between those 2 sets of points
        Line line = new Line();
        line.setStartX(edgePointX1);
        line.setStartY(edgePointY1);
        line.setEndX(edgePointX2);
        line.setEndY(edgePointY2);
        edgeLines.put(edge, line);
        graphPane.getChildren().add(line);
        //If the graph is directed draw circles at the end near the target node to indicate direction.
        if(directed){
            Circle circle = new Circle(edgePointX2, edgePointY2, 3);
            graphPane.getChildren().add(circle);
        }
    }
}
