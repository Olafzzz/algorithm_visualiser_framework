package uk.ac.aber.cs394.olz1.model.implementation;

import uk.ac.aber.cs394.olz1.model.interfaces.IEdge;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;
import uk.ac.aber.cs394.olz1.model.interfaces.TypeOfStep;

import java.util.ArrayList;

/**
 * Class to store information that is passed on to the controller about the current step that took place.
 * This contains the type of step from the enum, current node, target node, the edge in between those nodes and a message
 * that is going to be visualised underneath the graph.
 */
public class TraversalStep {
    private final TypeOfStep type;
    private final INode current;
    private final INode target;
    private final IEdge edge;
    private final String message;
    private final String dataStructure;
    private final ArrayList<INode> path;
    private final ArrayList<INode> visitedNodes;


    /**
     * Constructor method for the traversal step
     * Note - not all parameters are always needed therefore sometimes some might be set to null
     * @param type is the type of step from the enum, this lets the ScreenController know what to do with the visualisation.
     * @param current is the current node.
     * @param target is the target node.
     * @param edge is the edge between current and target node.
     * @param message is the message that describes the step.
     * @param dataStructure is the data structure snapshot at a given step achieved by getting a datastrucutre.toString() in the algorithm implementation.
     * @param path is an arraylist that has all the parent nodes to the end node in order from end node to parent node.
     **/

    public TraversalStep(TypeOfStep type, INode current, INode target, IEdge edge, String message, String dataStructure, ArrayList<INode> path, ArrayList<INode> visitedNodes) {
        this.type = type;
        this.current = current;
        this.target = target;
        this.edge = edge;
        this.message = message;
        this.dataStructure = dataStructure;
        this.path = path;
        this.visitedNodes = visitedNodes;
    }

    public TypeOfStep getType(){return this.type;}

    public INode getCurrent(){return this.current;}

    public INode getTarget(){return this.target;}

    public IEdge getEdge(){return this.edge;}

    public String getMessage(){return this.message;}

    public String getDataStructure(){return this.dataStructure;}

    public ArrayList<INode> getPath(){return this.path;}

    public ArrayList<INode> getVisitedNodes(){return this.visitedNodes;}
}
