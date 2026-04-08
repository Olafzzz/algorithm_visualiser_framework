package uk.ac.aber.cs394.olz1.model.implementation;

import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;

public class DijkstraImplementation extends GeneralAlgorithmImplementation{
    private PriorityQueue<INode> priorityQueue;

    @Override
    public void start(IGraph graph, INode startNode, INode endNode) {
        this.graph = graph;
        this.startNode = startNode;
        this.endNode = endNode;
        childParentMap = new HashMap<>();
        visitedNodes = new ArrayList<>();
        graph.reset();
        priorityQueue = new PriorityQueue<>();
        priorityQueue.add(startNode);
        startNode.setVisited(true);
        neighbouringNodes = null;
        hasStarted = false;
        hasFinished = false;
        System.out.println("Visualisation of Dijkstra started");
    }

    @Override
    public boolean hasNextStep() {
        return !hasFinished && (!priorityQueue.isEmpty() || neighbouringNodes != null || !hasStarted);
    }

    @Override
    public TraversalStep nextStep() {
        return null;
    }
}
