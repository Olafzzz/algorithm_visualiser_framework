package uk.ac.aber.cs394.olz1.model.implementation;

import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;
import uk.ac.aber.cs394.olz1.model.interfaces.TypeOfStep;

import java.util.ArrayList;
import java.util.Stack;

/**
 * Implementation of the DFS algorithm which can be used to traverse the graph.
 * The unique field for this class is the stack.
 */
public class DFSImplementation extends GeneralAlgorithmImplementation{
    private Stack<INode> stack;

    /**
     * This method is initialised with a graph, a start node and an end node to give information about the graph
     * that is going to be traversed and at which node the algorithm should start and finish.
     * This method also makes sure to reset any changes made prior.
     * If the explore all mode is selected the algorithm does not use the end node until the end to mark the last node
     * that has been visited.
     * Difference between DFS and BFS class is the initalisation of the stack rather than the queue.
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
        stack = new Stack<>();
        stack.push(startNode);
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
        return !hasFinished && (!stack.isEmpty() || neighbouringNodes != null || !hasStarted);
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
            currentNode = stack.pop();
            visitedNodes.add(currentNode);
            if(currentNode.equals(endNode) && !graph.exploreAllCheck()){
                dataStructureVisualisation = stack.toString();
                hasFinished = true;
                return finishingMessage(currentNode);
            }
            neighbouringNodes = graph.getNeighbours(currentNode).iterator();

            return new TraversalStep(TypeOfStep.VISIT, currentNode, null, null, "At " + currentNode.getId() + " the possible nodes to visit are: " + graph.getNeighbours(currentNode), stack.toString(),null, visitedNodes);
        }
        /*
        Checks if there are any neighbours left, if so it makes the nextNode the next neighbour and
        adds it to the stack. This returns the information that the edge has been checked and informs which node is
        added to the stack. Marks the node as visited. Sets the currentNode as the parent of the next node.
        */
        if(neighbouringNodes.hasNext()) {
            INode nextNode = neighbouringNodes.next();
            if(!nextNode.isVisited()){
                stack.push(nextNode);
                nextNode.setVisited(true);
                nextNode.setParent(currentNode);
                return new TraversalStep(TypeOfStep.CHECK_EDGE, currentNode, nextNode, graph.getEdge(currentNode, nextNode), "Adding " + nextNode.getId() + " to the stack.", stack.toString(),null, visitedNodes);
            }
            //This returns a new step to inform of no changes if a node has already been visited but there is another outgoing edge to it.
            return new TraversalStep(TypeOfStep.NO_UPDATE, currentNode, nextNode, graph.getEdge(currentNode,nextNode), "Node " + nextNode + " has already been added to the stack so no update needed.", null, null, null);
        }
        /*
        Checks if there is no more nodes in the Stack and the end node has not been checked, if so returns a failed message. Only for pathfinding.
        If explore all mode selected then when the final node is reached and no more are reachable make the endNode the current node and return the special
        message for all connected nodes visited.
         */
        if(stack.isEmpty()){
            if(!graph.exploreAllCheck() && !endNode.isVisited()){
                hasFinished = true;
                return failedMessage();
            }
            else{
                endNode = currentNode;
                dataStructureVisualisation = stack.toString();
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
