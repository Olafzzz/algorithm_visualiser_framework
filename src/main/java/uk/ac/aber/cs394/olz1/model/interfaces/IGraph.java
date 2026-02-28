package uk.ac.aber.cs394.olz1.model.interfaces;

import java.util.Collection;

public interface IGraph {
    Collection<INode> getNodes();

    Collection<IEdge> getEdges();

    Collection<INode> getNeighbours(INode node);

    IEdge getEdge(INode outNode, INode inNode);

    void reset();


}
