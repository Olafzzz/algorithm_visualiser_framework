package uk.ac.aber.cs394.olz1.model.interfaces;

public interface IAlgorithm {
    void start(IGraph graph, INode startNode, INode endNode);

    boolean hasNextStep();
}
