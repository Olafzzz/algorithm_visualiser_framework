package uk.ac.aber.cs394.olz1.model.implementation;

import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;
import uk.ac.aber.cs394.olz1.model.interfaces.TypeOfStep;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Stack;

public class DFSImplementation extends GeneralAlgorithmImplementation{
    private Stack<INode> stack;

    @Override
    public void start(IGraph graph, INode startNode, INode endNode){
        this.graph = graph;
        this.startNode = startNode;
        this.endNode = endNode;
        childParentMap = new HashMap<>();
        graph.reset();
        stack = new Stack<>();
        stack.add(startNode);
        startNode.setVisited(true);
        neighbouringNodes = null;
        hasStarted = false;
        hasFinished = false;
        System.out.println("Visualisation of Dfs started");
    }

    @Override
    public boolean hasNextStep() {
        return !hasFinished && (!stack.isEmpty() || neighbouringNodes != null || !hasStarted);
    }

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
            currentNode.setVisited(true);
            if(currentNode.equals(endNode)){
                dataStructureVisualisation = stack.toString();
                hasFinished = true;
                return finishingMessage(currentNode);
            }
            neighbouringNodes = graph.getNeighbours(currentNode).iterator();

            return new TraversalStep(TypeOfStep.VISIT, currentNode, null, null, "At " + currentNode.getId() + " the possible nodes to visit are: " + graph.getNeighbours(currentNode), stack.toString(),null);
        }
        /*
        Checks if there are any neighbours left, if so it makes the nextNode the next neighbour, marks it as visited and
        adds it to the queue. This returns the information that the edge has been checked and informs which node is
        added to the queue.
        */
        if(neighbouringNodes.hasNext()) {
            INode nextNode = neighbouringNodes.next();
            if(!nextNode.isVisited()){
                stack.push(nextNode);
                childParentMap.putIfAbsent(nextNode, currentNode);
                return new TraversalStep(TypeOfStep.CHECK_EDGE, currentNode, nextNode, graph.getEdge(currentNode, nextNode), "Adding " + nextNode.getId() + " to the stack.", stack.toString(),null);
            }
            //This returns a new step to ignore if a node has already been visited but there is another outgoing edge to it.
            return nextStep();
        }
        /*
        If there is no path to explore to reach end node from current node return the fail message
         */
        if(stack.isEmpty() && !endNode.isVisited()){
            hasFinished = true;
            return failedMessage();
        }
        /*
        If there is no more neighbours for that node set the iterator to null so that nextStep() is called again and
        it can get a new current node.
         */
        neighbouringNodes = null;
        return nextStep();
    }
}
