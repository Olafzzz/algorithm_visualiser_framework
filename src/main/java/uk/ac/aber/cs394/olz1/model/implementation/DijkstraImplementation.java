package uk.ac.aber.cs394.olz1.model.implementation;

import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;
import uk.ac.aber.cs394.olz1.model.interfaces.TypeOfStep;

import java.util.*;

/**
 * Implementation of the Dijkstra algorithm which can be used to traverse the graph.
 * The unique field for this class is the priority queue.
 */
public class DijkstraImplementation extends GeneralAlgorithmImplementation{
    private PriorityQueue<INode> priorityQueue;

    /**
     * This method is initialised with a graph, a start node and an end node to give information about the graph
     * that is going to be traversed and at which node the algorithm should start and finish.
     * If the explore all mode is selected the algorithm does not use the end node until the end to mark the last node
     * that has been visited.
     * For Dijkstra this method marks the distance of all nodes to the MAX_VALUE of the double type except the start
     * node which is set to 0.
     * This method also makes sure to reset any changes made prior.
     * @param graph is the graph the algorithm is going to traverse
     * @param startNode is the start node that has been declared in the graph file
     * @param endNode is the end node that has been declared in the graph file
     */
    @Override
    public void start(IGraph graph, INode startNode, INode endNode) {
        this.graph = graph;
        this.startNode = startNode;
        this.endNode = endNode;
        visitedNodes = new ArrayList<>();
        graph.reset();
        priorityQueue = new PriorityQueue<>(Comparator.comparingDouble(INode::getDistance));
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
        priorityQueue.add(startNode);
    }

    /**
     * Method checks if the algorithm has any more steps or if it has finished
     * @return true if algorithm has more steps to go through.
     */
    @Override
    public boolean hasNextStep() {
        return !hasFinished && (!priorityQueue.isEmpty() || neighbouringNodes != null || !hasStarted);
    }

    /**
     * This method represents a singular step of the algorithm and is designed to allow the user to step through the
     * algorithm step by step.
     * @return TraversalStep which gives information about the step to the Controller which then can decide what action
     * to undertake when visualising the step.
     */
    @Override
    public TraversalStep nextStep() {
        //Checks if the traversal has started, if not return the step indicating to display the starting message.
        if(!hasStarted){
            hasStarted = true;
            return startingMessage();
        }
        //Checks if there is no more neighbouring nodes to check
        if(neighbouringNodes == null){
            //Get next node from the priority queue and skip if its already been visited.
            currentNode = priorityQueue.poll();
            if(currentNode.isVisited()){
                return nextStep();
            }
            //Mark as visited and add it to the list of visited nodes.
            visitedNodes.add(currentNode);
            currentNode.setVisited(true);
            //Check if it is the end node, if so finish the traversal.
            if(currentNode.equals(endNode) && !graph.exploreAllCheck()){
                dataStructureVisualisation = priorityQueue.toString();
                hasFinished = true;
                return finishingMessage(currentNode);
            }
            //Get all neighbouring nodes and return a visit step.
            neighbouringNodes = graph.getNeighbours(currentNode).iterator();
            return new TraversalStep(TypeOfStep.VISIT, currentNode, null, null, "At " + currentNode.getId() + " the possible nodes to visit are: " + graph.getNeighbours(currentNode), priorityQueue.toString(),null, visitedNodes);
        }
        //Check if there are any more neighbours and for each neighbour compare the distance of the neighbouring node against the distance of the current node + weight.
        if(neighbouringNodes.hasNext()){
            INode neighbour = neighbouringNodes.next();
            double newDistance = currentNode.getDistance() + graph.getEdge(currentNode,neighbour).getWeight();
            if(newDistance < neighbour.getDistance()){
                //Remove from priority queue in order to set the new distance and the new parent and re-add the neighbour node to the queue.
                priorityQueue.remove(neighbour);
                neighbour.setDistance(newDistance);
                neighbour.setParent(currentNode);
                priorityQueue.add(neighbour);
                //Return step of relax edge type.
                return new TraversalStep(TypeOfStep.RELAX_EDGE, currentNode, neighbour, graph.getEdge(currentNode,neighbour), "Better path found so updating distance to " + newDistance + " and parent to " + currentNode, priorityQueue.toString(), null, visitedNodes);
            }
            //If there was no update to the distance return no update step informing that the path was not changed.
            return new TraversalStep(TypeOfStep.NO_UPDATE, currentNode, neighbour, graph.getEdge(currentNode,neighbour), "No better path found therefore no update.", null, null, null);
        }
        /*
        Checks if there is no more nodes in the Priority Queue and the end node has not been checked, if so returns a failed message. Only for pathfinding.
        If explore all mode selected then when the final node is reached and no more are reachable make the endNode the current node and return the special
        message for all connected nodes visited.
         */
        if(priorityQueue.isEmpty()){
            if(!graph.exploreAllCheck() && !endNode.isVisited()){
                hasFinished = true;
                return failedMessage();
            }
            else{
                endNode = currentNode;
                dataStructureVisualisation = priorityQueue.toString();
                hasFinished = true;
                return allConnectedNodesVisitedMessage(currentNode);
            }
        }
        //Set neighbours to null after the iterator goes through all neighbours and go through the method again.
        neighbouringNodes = null;
        return nextStep();
    }
}
