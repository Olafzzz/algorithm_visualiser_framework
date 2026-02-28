package uk.ac.aber.cs394.olz1.model.interfaces;

public interface INode {
    String getId();

    double getX();

    double getY();

    void setVisited(boolean visited);

    boolean isVisited();

}
