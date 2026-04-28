package uk.ac.aber.cs394.olz1.util;

import uk.ac.aber.cs394.olz1.model.implementation.Edge;
import uk.ac.aber.cs394.olz1.model.implementation.Graph;
import uk.ac.aber.cs394.olz1.model.implementation.Node;
import uk.ac.aber.cs394.olz1.model.interfaces.IEdge;
import uk.ac.aber.cs394.olz1.model.interfaces.IGraph;
import uk.ac.aber.cs394.olz1.model.interfaces.INode;

import java.io.*;

/**
 * Class used to create a graph from a text file with a specific format provided
 */
public class GraphTextLoader {
    private boolean directedSelected = false;

    /**
     * Method that loads in the graph having provided the file path.
     */
    public IGraph LoadGraph(String filePath){
        //Counter to check what part of file is currently being read.
        int partOfFile = 0;
        //Create a new graph
        IGraph graph = new Graph();
        try{
            //Create a reader and a String to store each line in
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            String fileLine;
            //Read while there is a next line
            while((fileLine = reader.readLine()) != null && graph.getErrorMessage()==null){
                //Trim the current line to get rid of whitespaces at beginning or at the end
                fileLine = fileLine.trim();
                //Check if the line begins with a # (the file is formatted in a way to use # comments to separate up the file
                if(fileLine.startsWith("#")){
                    //Update the counter to signify what part of the file is currently being read and skip the line
                    partOfFile++;
                    continue;
                }
                //Skip empty lines
                if(fileLine.isEmpty()){
                    continue;
                }
                //Regular expression that splits the line-up by whitespaces making each element a string and easy to access, adds it to a string array named partOfLine
                String[] partOfLine = fileLine.split("\\s+");
                //Switch case using which part of file is currently being read for the cases determining what operations take place.
                switch(partOfFile){
                    //Checks if any of the lines start with hashtags if not it's clear that the format is wrong and returns the error message.
                    case 0:
                        graph.setErrorMessage("Invalid file format provided.");
                        break;
                    //Checks whether the graph is directional("Y") or not ("N") if not marked with either of those return error.
                    case 1:
                        String directed = partOfLine[0];
                        directed = directed.toUpperCase();
                        if(directed.equals("Y")) {
                            graph.setDirected(true);

                        }
                        else if (directed.equals("N")) {
                            graph.setDirected(false);
                        }
                        else{
                            graph.setErrorMessage("Invalid file format provided, no indication whether the graph is directed or not.");
                        }
                        directedSelected = true;
                        break;
                    //Adding nodes to the graph
                    case 2:
                        //Check if the string array contains exactly 3 parts
                        if(partOfLine.length == 3){
                            //Convert the pieces of string into suitable types and create a node, then add it to the graph
                            String id = partOfLine[0];
                            double x = Double.parseDouble(partOfLine[1]);
                            double y = Double.parseDouble(partOfLine[2]);
                            INode node = new Node(id, x, y);
                            graph.addNode(node);
                        }
                        //If the array is not of the correct size return an error
                        else if(graph.getErrorMessage() == null){
                            graph.setErrorMessage("Invalid Node(s): Missing Node Components");
                        }
                        break;

                    //Adding edges to the graph
                    case 3:
                        //Check if the graph has no nodes, if so return an error.
                        if(graph.getNodes().isEmpty() && graph.getErrorMessage()==null ){
                            graph.setErrorMessage("Missing line(s): No nodes provided.");
                        }
                        //Check the array size matches the amount of arguments needed for edge creation
                        if(partOfLine.length == 3){
                            //Check if the nodes the edge uses exist.
                            if(graph.getNodeById(partOfLine[0]) != null && graph.getNodeById(partOfLine[1]) != null){
                                //Convert the string elements to the needed variables.
                                INode outNode = graph.getNodeById(partOfLine[0]);
                                INode targetNode = graph.getNodeById(partOfLine[1]);
                                double edgeWeight = Double.parseDouble(partOfLine[2]);
                                //Check if the weight is negative, if so return an error.
                                if(edgeWeight < 0 && graph.getErrorMessage() == null){
                                    graph.setErrorMessage("Edge weights cannot be negative.");
                                }
                                //If the edge does not exist create it and add it to the graph.
                                if(graph.getEdge(outNode, targetNode) == null){
                                    IEdge edge = new Edge(outNode, targetNode, edgeWeight);
                                    graph.addEdge(edge);
                                    //If the graph is undirected create the reverse of the edge and add it to the graph.
                                    if(!graph.isDirected() && graph.getEdge(targetNode, outNode) == null){
                                        IEdge oppositeEdge = new Edge(targetNode, outNode, edgeWeight);
                                        graph.addEdge(oppositeEdge);
                                    }
                                }
                            }
                            //If the nodes don't exist set an error
                            else if(graph.getErrorMessage() == null){
                                graph.setErrorMessage("Invalid Edge(s): Edge connects non existent node(s).");
                            }
                        }
                        //If the array is not of the correct size set an error.
                        else if(graph.getErrorMessage() == null){
                            graph.setErrorMessage("Invalid Edge(s): Missing Edge Components");
                        }
                        break;

                    //Setting the start node
                    case 4:
                        //Check for no edges in file and set an error
                        if(graph.getEdges().isEmpty() && graph.getErrorMessage()==null ){
                            graph.setErrorMessage("Missing line(s): No edges provided.");
                        }
                        //Check if node exists then set it as start node
                        if(graph.getNodeById(partOfLine[0]) != null){
                            graph.setStartNode(graph.getNodeById(partOfLine[0]));
                        }
                        //If it does not exist set an error
                        else if(graph.getErrorMessage() == null){
                            graph.setErrorMessage("Invalid start node provided.");
                        }
                        break;

                    //Setting the end node
                    case 5:
                        //Check if the mode is pathfinding
                        if(!graph.exploreAllCheck()){
                            //Check if the node exists and then set it as end node
                            if(graph.getNodeById(partOfLine[0]) != null){
                                graph.setEndNode(graph.getNodeById(partOfLine[0]));
                            }
                            //If the node doesn't exist set the error message.
                            else if(graph.getErrorMessage() == null){
                                graph.setErrorMessage("Invalid end node provided.");
                            }
                            break;
                        }
                        break;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        //These checks should catch missing lines
        if(!directedSelected && graph.getErrorMessage()==null){
            graph.setErrorMessage("Missing line: No indication of whether the graph is directed or not.");
        }
        if(graph.getStartNode() == null && graph.getErrorMessage()==null){
            graph.setErrorMessage("Missing line: No indication of start node.");
        }
        //Returns the graph
        return graph;
    }

}
