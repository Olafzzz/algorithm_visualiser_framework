package uk.ac.aber.cs394.olz1.util;


import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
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
    private List<INode> nodes;
    private List<IEdge> edges;
    private Map<IEdge, Line> edgeLines = new HashMap<>();
    private Map<INode, Circle> nodeCircles = new HashMap<>();
    private List<Text> listOfWeights = new ArrayList<>();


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
            ArrayList<Double> edgePoints;
            edgePoints = getEdgePoints(edge);
            Line line = new Line();
            line.setStartX(edgePoints.get(0));
            line.setStartY(edgePoints.get(1));
            line.setEndX(edgePoints.get(2));
            line.setEndY(edgePoints.get(3));
            edgeLines.put(edge, line);
            graphPane.getChildren().add(line);
            if(graph.isDirected()){
                Circle circle = new Circle(edgePoints.get(2), edgePoints.get(3), 3);
                graphPane.getChildren().add(circle);
            }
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
            //Get the edge points for each edge and set the weight visualisation near the outgoing node.
            ArrayList<Double> edgePoints;
            edgePoints = getEdgePoints(edge);
            Text weight = new Text();
            if(!graph.isDirected()){
                if(!edge.isWeightVisualised()){
                    weight.setText(String.valueOf(edge.getWeight()));
                    weight.setX(edgePoints.get(0));
                    weight.setY(edgePoints.get(1));
                    //If the graph is not directed make sure to only visualise the weight once for the edge.
                    if(graph.getEdge(edge.getTarget(),edge.getSource()) != null){
                        graph.getEdge(edge.getTarget(),edge.getSource()).setWeightVisualised(true);
                    }
                    edge.setWeightVisualised(true);
                }
            }
            else{
                weight.setText(String.valueOf(edge.getWeight()));
                weight.setX(edgePoints.get(0));
                weight.setY(edgePoints.get(1));
            }
            //Add the weights to the list of weights (needed for looping over when removing weights from the graph)
            listOfWeights.add(weight);
            weight.setFill(Color.PURPLE);
            weight.setFont(Font.font("Verdana", FontWeight.EXTRA_BOLD, 10));
            graphPane.getChildren().add(weight);
        }
    }

    /**
     * Removes the visualisation of weights of the edges.
     * @param graphPane the pane where the graph is found.
     */
    public void removeWeight(Pane graphPane){
        //Goes through all visualised weights and removes them
        for(Text weight : listOfWeights){
            graphPane.getChildren().remove(weight);
        }
    }

    /**
     * Method used to determine the points from the outeredges of each of the nodes so the line is drawn between them but
     * not through them allowing a circle to be placed at the end to indicate an arrow later on.
     * @param edge is the edge we want to calculate the edge points for.
     * @return edgePoints which is an arraylist of the points in the order of (x1, y1, x2, y2)
     */
    public ArrayList<Double> getEdgePoints(IEdge edge){
        //Creates a new arraylist to hold the edge points
        ArrayList<Double> edgePoints = new ArrayList<>();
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
        //Add edgePoints to array list in order of x1 y1 x2 y2.
        edgePoints.add(edgePointX1);
        edgePoints.add(edgePointY1);
        edgePoints.add(edgePointX2);
        edgePoints.add(edgePointY2);
        //returns the list of edge points
        return edgePoints;
    }
}
