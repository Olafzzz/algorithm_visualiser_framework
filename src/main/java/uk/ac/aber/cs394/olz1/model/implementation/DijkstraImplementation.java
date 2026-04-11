package uk.ac.aber.cs394.olz1.model.implementation;

import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;
import uk.ac.aber.cs394.olz1.model.interfaces.TypeOfStep;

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
        if(neighbouringNodes == null){
            currentNode = priorityQueue.poll();
            if(currentNode.isVisited()){
                return nextStep();
            }
            visitedNodes.add(currentNode);
            currentNode.setVisited(true);
            if(currentNode.equals(endNode)){
                dataStructureVisualisation = priorityQueue.toString();
                hasFinished = true;
                return finishingMessage(currentNode);
            }
            neighbouringNodes = graph.getNeighbours(currentNode).iterator();
            return new TraversalStep(TypeOfStep.VISIT, currentNode, null, null, "At " + currentNode.getId() + " the possible nodes to visit are: " + graph.getNeighbours(currentNode), priorityQueue.toString(),null, visitedNodes.toString());
        }

        if(neighbouringNodes.hasNext()){
            INode neighbour = neighbouringNodes.next();
            double newDistance = currentNode.getDistance() + graph.getEdge(currentNode,neighbour).getWeight();
            if(newDistance < neighbour.getDistance()){
                priorityQueue.remove(neighbour);
                neighbour.setDistance(newDistance);
                neighbour.setParent(currentNode);
                priorityQueue.add(neighbour);
                return new TraversalStep(TypeOfStep.RELAX_EDGE, currentNode, neighbour, graph.getEdge(currentNode,neighbour), "Better path found so updating distance and parent.", priorityQueue.toString(), null, visitedNodes.toString());
            }
            return new TraversalStep(TypeOfStep.NO_UPDATE, currentNode, neighbour, graph.getEdge(currentNode,neighbour), "No better path found therefore no update.", null, null, null);
        }
        if(priorityQueue.isEmpty() && !endNode.isVisited()){
            hasFinished = true;
            return failedMessage();
        }
        neighbouringNodes = null;
        return nextStep();
    }
}
