package uk.ac.aber.cs394.olz1.model.implementation;

import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;
import uk.ac.aber.cs394.olz1.model.interfaces.TypeOfStep;

import java.util.*;

/**
 * Class that implements the BFS algorithm that traverses the graph.
 * The unique fields for BFS is a Queue to store the visited nodes.
 */
public class BFSImplementation extends GeneralAlgorithmImplementation{
    private Queue<INode> queue;

    /**
     * This method is initialised with a graph, a start node and an end node to give information about the graph
     * that is going to be traversed and at which node the algorithm should start and finish.
     * If the explore all mode is selected the algorithm does not use the end node until the end to mark the last node
     * that has been visited.
     * This method also makes sure to reset any changes made prior.
     * @param graph is the graph the algorithm is going to traverse
     * @param startNode is the start node that has been declared in the graph file
     * @param endNode is the end node that has been declared in the graph file
     */
    @Override
    public void start(IGraph graph, INode startNode, INode endNode){
        this.graph = graph;
        this.startNode = startNode;
        this.endNode = endNode;
        visitedNodes = new ArrayList<>();
        graph.reset();
        queue = new LinkedList<>();
        queue.add(startNode);
        startNode.setVisited(true);
        neighbouringNodes = null;
        hasStarted = false;
        hasFinished = false;
    }

    /**
     * Method checks if the algorithm has any more steps or if it has finished
     * @return true if algorithm has more steps to go through.
     */
    @Override
    public boolean hasNextStep() {
        return !hasFinished && (!queue.isEmpty() || neighbouringNodes != null || !hasStarted);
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
        /*
        Checks if the neighbouring nodes are empty if so it gets a new node from the queue and checks if it is the goal
        If not it gets the neighbours of that node and stores them.
        This is a step which then returns the type visit as we are visiting a new node and getting the neighbours as well
        as looking at all the possible nodes.
        */
        if(neighbouringNodes == null){
            currentNode = queue.poll();
            visitedNodes.add(currentNode);
            if(currentNode.equals(endNode) && !graph.exploreAllCheck()){
                dataStructureVisualisation = queue.toString();
                hasFinished = true;
                return finishingMessage(currentNode);
            }
            neighbouringNodes = graph.getNeighbours(currentNode).iterator();

            return new TraversalStep(TypeOfStep.VISIT, currentNode, null, null, "At " + currentNode.getId() + " the possible nodes to visit are: " + graph.getNeighbours(currentNode), queue.toString(),null, visitedNodes);
        }
        /*
        Checks if there are any neighbours left, if so it makes the nextNode the next neighbour, marks it as visited and
        adds it to the queue. This returns the information that the edge has been checked and informs which node is
        added to the queue.
        */
        if(neighbouringNodes.hasNext()) {
          INode nextNode = neighbouringNodes.next();
          if(!nextNode.isVisited()){
              nextNode.setVisited(true);
              queue.add(nextNode);
              nextNode.setParent(currentNode);
              return new TraversalStep(TypeOfStep.CHECK_EDGE, currentNode, nextNode, graph.getEdge(currentNode, nextNode), "Adding " + nextNode.getId() + " to queue.", queue.toString(),null, visitedNodes);
          }
            //This returns a new step to inform of no changes if a node has already been visited but there is another outgoing edge to it.
            return new TraversalStep(TypeOfStep.NO_UPDATE, currentNode, nextNode, graph.getEdge(currentNode,nextNode), "Node " + nextNode + " has already been added to queue so no update needed.", null, null, null);
        }
        /*
        Checks if there is no more nodes in the Queue and the end node has not been checked, if so returns a failed message. Only for pathfinding.
        If explore all mode selected then when the final node is reached and no more are reachable make the endNode the current node and return the special
        message for all connected nodes visited.
         */
        if(queue.isEmpty()){
            if(!graph.exploreAllCheck() && !endNode.isVisited()){
                hasFinished = true;
                return failedMessage();
            }
            else{
                endNode = currentNode;
                dataStructureVisualisation = queue.toString();
                hasFinished = true;
                return allConnectedNodesVisitedMessage(currentNode);
            }
        }
        /*
        If there is no more neighbours for that node set the iterator to null so that nextStep() is called again and
        it can get a new current node.
         */
        neighbouringNodes = null;
        return nextStep();
    }




}
