package uk.ac.aber.cs394.olz1.model.implementation;

import uk.ac.aber.cs394.olz1.model.interfaces.INode;

/**
 * Class that implements the INode interface
 */
public class Node implements INode {
    String id;
    double x;
    double y;
    double weight;
    boolean visited;

    /**
     * Constructor for the node class
     * @param id is node's unique id
     * @param x is the node's x co-ordinate
     * @param y is the node's y co-ordinate
     */
    public Node(String id, double x, double y){
        this.id = id;
        this.x = x;
        this.y = y;
    }

    @Override
    public String getId(){
        return this.id;
    }

    @Override
    public double getX(){
        return this.x;
    }

    @Override
    public double getY(){
        return this.y;
    }

    @Override
    public void setVisited(boolean visited){
        this.visited = visited;
    }

    @Override
    public boolean isVisited(){
        return visited;
    }

    @Override
    public double getWeight(){return this.weight;}

    @Override
    public void setWeight(double weight){this.weight = weight;}

    @Override
    public String toString(){return id;}



}
