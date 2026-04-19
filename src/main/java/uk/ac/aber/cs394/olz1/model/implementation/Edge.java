package uk.ac.aber.cs394.olz1.model.implementation;

import uk.ac.aber.cs394.olz1.model.interfaces.IEdge;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;

/**
 * Class that implements the IEdge interface
 */

public class Edge implements IEdge {
    private final INode source;
    private final INode target;
    private final double weight;
    private boolean weightVisualised;

    /**
     * Constructor for the edge class
     * @param source is the source node
     * @param target is the target node
     * @param weight is the weight of the edge
     */
    public Edge(INode source, INode target, double weight){
        this.source = source;
        this.target = target;
        this.weight = weight;
    }

    @Override
    public INode getSource(){
        return this.source;
    }

    @Override
    public INode getTarget(){
        return this.target;
    }

    @Override
    public double getWeight(){
        return this.weight;
    }

    @Override
    public String toString(){return this.source.toString() + " -> " + this.target.toString();}

    @Override
    public void setWeightVisualised(boolean visualised){this.weightVisualised = visualised;}

    @Override
    public boolean isWeightVisualised(){return this.weightVisualised;}
}
