package uk.ac.aber.cs394.olz1.model.implementation;

import uk.ac.aber.cs394.olz1.model.interfaces.IEdge;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;

import java.util.*;

/**
 * Graph class implements the IGraph interface
 */

public class Graph implements IGraph {
    /**
     * Hashmap of nodes (key value) and edges (corresponding edges to a node will be the value for that node)
     */
    private final Map<INode, List<IEdge>> adjacencyListGraph = new HashMap<>();

    private INode startNode;

    private INode endNode;

    private String errorMessage = null;

    private boolean directed = false;

    private boolean exploreAll = false;
    /**
     * Adds a node to the hashmap if the node doesn't exist already
     * The ArrayList is a space where all the edges will be stored for that node
     * @param node that is being added to the hashmap
     */
    @Override
    public void addNode(INode node){
        adjacencyListGraph.putIfAbsent(node, new ArrayList<>());
    }

    /**
     * Adds an edge to the hashmap to a corresponding node (the key) by getting the source node of that edge
     * @param edge is the edge to be added to a node
     */
    @Override
    public void addEdge(IEdge edge){
        adjacencyListGraph.get(edge.getSource()).add(edge);
    }

    @Override
    public Collection<INode> getNodes(){
        return adjacencyListGraph.keySet();
    }

    @Override
    public Collection<IEdge> getEdges(){
        List<IEdge> edges = new ArrayList<>();
        for(List<IEdge> list: adjacencyListGraph.values()){
            edges.addAll(list);
        }
        return edges;
    }

    @Override
    public Collection<INode> getNeighbours(INode node){
        List<INode> neighbours = new ArrayList<>();
        List<IEdge> edges = adjacencyListGraph.get(node);
        if(edges != null){
            for(IEdge edge: edges){
                INode neighbour = edge.getTarget();
                neighbours.add(neighbour);
            }
        }
        return neighbours;
    }

    @Override
    public IEdge getEdge(INode source, INode target){
        List<IEdge> sourceNodeEdges = adjacencyListGraph.get(source);
        for(IEdge edge: sourceNodeEdges){
            INode destination = edge.getTarget();
            if(destination.equals(target)){
                return edge;
            }
        }
        return null;
    }

    @Override
    public INode getNodeById(String id){
        for(INode node: adjacencyListGraph.keySet()){
            if(id.equals(node.getId())){
                return node;
            }
        }
        return null;
    }

    @Override
    public void reset(){
        for(INode node: adjacencyListGraph.keySet()){
            node.setVisited((false));
        }
    }

    @Override
    public void setStartNode(INode startNode){
        this.startNode = startNode;
    }

    @Override
    public void setEndNode(INode endNode){
        this.endNode = endNode;
    }

    @Override
    public INode getStartNode(){return this.startNode;}

    @Override
    public INode getEndNode(){return this.endNode;}

    @Override
    public void setErrorMessage(String errorMessage){this.errorMessage = errorMessage;}

    @Override
    public String getErrorMessage(){return this.errorMessage;}

    @Override
    public void setDirected(boolean directed){
        this.directed = directed;
    }

    @Override
    public boolean isDirected(){return this.directed;}

    @Override
    public void setExploreAll(boolean exploreAll){this.exploreAll = exploreAll;}

    @Override
    public boolean exploreAllCheck(){return this.exploreAll;}
}
