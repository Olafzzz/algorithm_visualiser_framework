package uk.ac.aber.cs394.olz1.model.implementation;

import uk.ac.aber.cs394.olz1.model.interfaces.IEdge;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;
import uk.ac.aber.cs394.olz1.model.interfaces.TypeOfStep;

import java.util.ArrayList;

/**
 * Class to store information that is passed on to the controller about the current step that took place.
 * This contains the type of step from the enum, current node, target node, the edge in between those nodes and a message
 * that is going to be visualized underneath the graph.
 */
public class TraversalStep {
    public final TypeOfStep type;
    public final INode current;
    public final INode target;
    public final IEdge edge;
    public final String message;
    public final String dataStructure;
    public final ArrayList<INode> path;


    /**
     * Constructor method for the traversal step
     * Note - not all parameters are always needed therefore sometimes some might be set to null
     * @param type
     * @param current
     * @param target
     * @param edge
     * @param message
     */
    public TraversalStep(TypeOfStep type, INode current, INode target, IEdge edge, String message, String dataStructure, ArrayList<INode> path){
        this.type = type;
        this.current = current;
        this.target = target;
        this.edge = edge;
        this.message = message;
        this.dataStructure = dataStructure;
        this.path = path;
    }

    public TypeOfStep getType(){return this.type;}

    public INode getCurrent(){return this.current;}

    public INode getTarget(){return this.target;}

    public IEdge getEdge(){return this.edge;}

    public String getMessage(){return this.message;}

    public String getDataStructure(){return this.dataStructure;}

    public ArrayList<INode> getPath(){return this.path;}
}
