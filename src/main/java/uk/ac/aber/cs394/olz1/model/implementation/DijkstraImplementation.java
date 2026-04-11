package uk.ac.aber.cs394.olz1.model.implementation;

import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;

import java.util.*;

public class DijkstraImplementation extends GeneralAlgorithmImplementation{
    private PriorityQueue<INode> priorityQueue;

    @Override
    public void start(IGraph graph, INode startNode, INode endNode) {
        this.graph = graph;
        this.startNode = startNode;
        this.endNode = endNode;
        visitedNodes = new ArrayList<>();
        graph.reset();
        priorityQueue = new PriorityQueue<>(Comparator.comparingDouble(INode::getDistance));
        priorityQueue.add(startNode);
        startNode.setVisited(true);
        neighbouringNodes = null;
        hasStarted = false;
        hasFinished = false;
        double maxDistance = Double.MAX_VALUE;
        Collection<INode> listOfNodes = graph.getNodes();
        for(INode node: listOfNodes){
            if(node != startNode) {
                node.setDistance(maxDistance);
            }
        }
        startNode.setDistance(0);
        System.out.println("Visualisation of Dijkstra started");
    }

    @Override
    public boolean hasNextStep() {
        return !hasFinished && (!priorityQueue.isEmpty() || neighbouringNodes != null || !hasStarted);
    }

    @Override
    public TraversalStep nextStep() {
        //Checks if the traversal has started, if not return the step indicating to display the starting message.
        if(!hasStarted){
            hasStarted = true;
            return startingMessage();
        }
        return null;
    }
}
