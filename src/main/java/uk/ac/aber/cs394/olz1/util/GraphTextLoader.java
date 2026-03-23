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
                //Regex expression that splits the line-up by whitespaces making each element a string and easy to access
                String[] partOfLine = fileLine.split("\\s+");
                //Switch case using which part of file is currently being read for the cases determining what operations take place.
                switch(partOfFile){
                    case 0:
                        graph.setErrorMessage("Invalid file format provided");
                        break;
                    //Adding nodes to the graph
                    case 1:
                        String id = partOfLine[0];
                        double x = Double.parseDouble(partOfLine[1]);
                        double y = Double.parseDouble(partOfLine[2]);
                        INode node = new Node(id, x, y);
                        graph.addNode(node);
                        break;

                    //Adding edges to the graph
                    case 2:
                        if(graph.getNodeById(partOfLine[0]) != null && graph.getNodeById(partOfLine[1]) != null ){
                            INode outNode = graph.getNodeById(partOfLine[0]);
                            INode targetNode = graph.getNodeById(partOfLine[1]);
                            double edgeWeight = Double.parseDouble(partOfLine[2]);
                            IEdge edge = new Edge(outNode, targetNode, edgeWeight);
                            graph.addEdge(edge);
                        }
                        else{
                            graph.setErrorMessage("Invalid edges in text file.");
                        }
                        break;

                    //Setting the start node
                    case 3:
                        if(graph.getNodeById(partOfLine[0]) != null){
                            graph.setStartNode(graph.getNodeById(partOfLine[0]));
                        }
                        else{
                            graph.setErrorMessage("No or invalid start node provided.");
                        }
                        break;

                    //Setting the end node
                    case 4:
                        if(graph.getNodeById(partOfLine[0]) != null){
                            graph.setEndNode(graph.getNodeById(partOfLine[0]));
                        }
                        else{
                            graph.setErrorMessage("No or invalid end node provided.");
                        }
                        break;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        //Returns the graph
        return graph;
    }

}
