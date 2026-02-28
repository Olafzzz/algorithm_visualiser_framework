package uk.ac.aber.cs394.olz1.model.interfaces;

public interface IEdge {
    INode getSource();

    INode getTarget();

    double getWeight();
}
