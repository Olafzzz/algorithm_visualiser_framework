package uk.ac.aber.cs394.olz1.model.implementation;

import uk.ac.aber.cs394.olz1.model.interfaces.IAlgorithm;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;
import uk.ac.aber.cs394.olz1.model.interfaces.TypeOfStep;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * This is an abstract class that contains all the information and methods that are shared between all 3 algorithms
 * This removes unnecessary repetition of code and allows specific implementations to extend this class.
 */
public abstract class GeneralAlgorithmImplementation implements IAlgorithm {
    protected INode startNode;
    protected INode endNode;
    protected IGraph graph;
    protected boolean hasStarted;
    protected boolean hasFinished;
    protected String dataStructureVisualisation;
    protected Iterator<INode> neighbouringNodes;
    protected INode currentNode;
    protected ArrayList<INode> visitedNodes = new ArrayList<>();

    /**
     * Starting message for all algorithms is always going to be the same therefore this is a method to identify and
     * inform about the starting node. Sends information to the controller allowing UI to be updated.
     * @return TraversalStep with the Start type, the start node and a message.
     */
    protected TraversalStep startingMessage(){
        return new TraversalStep(TypeOfStep.START, startNode, null, null, "Started Graph Traversal at Node: " + startNode.getId() + ". Target is: " + endNode, null,null, visitedNodes);
    }

    /**
     * Starting message for all algorithms is always going to be the same therefore this is a method to identify and
     * inform about the starting node. Sends information to the controller allowing UI to be updated.
     * @return TraversalStep with the Finish type, the current node which should be the final one and a message.
     */
    protected TraversalStep finishingMessage(INode currentNode){
        return new TraversalStep(TypeOfStep.FINISH, currentNode, null, null, "Visiting " + currentNode.getId()+ ". This node matches target therefore finishing traversal.", dataStructureVisualisation, finalPathOfTraversal(), visitedNodes);
    }

    /**
     * Finishing message to return all needed values of the traversal step for when the graph exploring is set to explore all mode
     * and all nodes connected have been visited.
     * @param currentNode which is the last node that has been visited.
     * @return TraversalStep containing all information for the ScreenController to process.
     */
    protected TraversalStep allConnectedNodesVisitedMessage(INode currentNode){
        return new TraversalStep(TypeOfStep.FINISH, currentNode, null, null, "Visiting " + currentNode.getId()+ ". This is the last connected node so all possible nodes have been explored.", dataStructureVisualisation, finalPathOfTraversal(), visitedNodes);
    }
    /**
     * The failMessage returns a message informing the user there is no path between start and end node,
     * this finishes the traversal without finding a path and will be general to all algorithm implementations.
     * @return TraversalStep with the FINISH type and a message informing that the node is unreachable.
     */
    protected TraversalStep failedMessage(){
        return new TraversalStep(TypeOfStep.FINISH, null,  endNode, null, "No path between start node and target node has been found.", null,null, visitedNodes);
    }

    /**
     * The method uses the end node and gets the parent of each node to reconstruct the path of traversal.
     * @return ArrayList of nodes that is the path of all visited nodes.
     */
    protected ArrayList<INode> finalPathOfTraversal(){
        ArrayList<INode> path = new ArrayList<>();
        INode currentNode = endNode;
        while(currentNode != startNode){
            path.add(currentNode);
            currentNode = currentNode.getParent();
        }
        path.add(startNode);
        return path;
    }
}
