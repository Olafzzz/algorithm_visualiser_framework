package uk.ac.aber.cs394.olz1.model.implementation;

import uk.ac.aber.cs394.olz1.model.interfaces.IAlgorithm;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;
import uk.ac.aber.cs394.olz1.model.interfaces.TypeOfStep;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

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
    protected Map<INode, INode> childParentMap = new HashMap<>();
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
        return new TraversalStep(TypeOfStep.START, startNode, null, null, "Started Graph Traversal at Node: " + startNode.getId() + ". Target is: " + endNode, null,null, visitedNodes.toString());
    }

    /**
     * Starting message for all algorithms is always going to be the same therefore this is a method to identify and
     * inform about the starting node. Sends information to the controller allowing UI to be updated.
     * @return TraversalStep with the Finish type, the current node which should be the final one and a message.
     */
    protected TraversalStep finishingMessage(INode currentNode){
        return new TraversalStep(TypeOfStep.FINISH, currentNode, null, null, "Visiting " + currentNode.getId()+ ". This node matches target therefore finishing traversal.", dataStructureVisualisation, finalPathOfTraversal(childParentMap), visitedNodes.toString());
    }

    /**
     * The failMessage returns a message informing the user there is no path between start and end node,
     * this finishes the traversal without finding a path and will be general to all algorithm implementations.
     * @return TraversalStep with the FINISH type and a message informing that the node is unreachable.
     */
    protected TraversalStep failedMessage(){
        return new TraversalStep(TypeOfStep.FINISH, null,  endNode, null, "No path between start node and target node has been found.", null,null, visitedNodes.toString());
    }

    /**
     * This function takes a map of nodes as keys and their parent nodes as values, this is then used to backtrack
     * by starting with end node and get the parent of that node until the start node is reached, all of those nodes
     * are added to an arraylist forming a path from the end node to the start node that is then returned.
     * @param childParentMap is the map of children as key and parents as values.
     * @return path is the arraylist containing the path from end node to start node.
     */
    protected ArrayList<INode> finalPathOfTraversal(Map<INode, INode>childParentMap){
        ArrayList<INode> path = new ArrayList<>();
        path.add(endNode);
        INode currentNode = endNode;
        if(!childParentMap.isEmpty()){
            while(currentNode != startNode){
                INode parent = childParentMap.get(currentNode);
                path.add(parent);
                currentNode = parent;
            }
        }
        return path;
    }
}
