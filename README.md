## Name
CS39440 Major Project olz1 - Algorithm Visualiser Framework.

## Description
This is the repository for the Major Project - Algorithm Visualiser Framework.

## Running The Project:
### Requirements: 
Must have Java installed.<br>
JDK version required - 21<br>
Windows OS<br>
### Running project with maven installed
If maven is installed on your device use the following command in the terminal:<br>
mvn clean javafx:run<br>
### Running project without maven locally installed 
The project uses a maven wrapper so it doesn't need a maven version to be locally installed, to run the project
the user needs to run this command in the terminal in the main folder of the project for windows <br>
.\mvnw.cmd clean javafx:run <br>


## Instructions 
### Loading of graph and creating a graph file: 
The way loading of graph works is through the use of text files structured in a specific manner.
Here are the instructions how to structure such files with explanations and a graph file example. <br> 
All steps have a heading starting with a hashtag ("#") followed by what is expected underneath. <br>
Example: <br>
#Directed(Y/N) <br>
Y <br>
The #Pathfinding or Explore all nodes (0/1) is used to indicate which mode of traversal is to be used <br>
Note: EndNode is only required for Pathfinding <br>
So for Pathfinding for example the file would look like: <br>
#Pathfinding or Explore all nodes (0/1) <br>
0 <br>
When creating nodes or edges make sure to leave spaces between each field.<br>
#Nodes(Node, X co-ordinate, Y co-ordinate) <br>
A 100 120 <br>
B 200 100 <br>
C 150 200 <br>
Where the A is the node id, 100 is the x co-ordinate and 120 is the y co-ordinate. <br>
Below is a full structure of how the graph file should look as well as there are some provided graph files in ./dev/GraphExampleFiles. <br>
### Example: 
#Directed(Y/N)<br>
N<br>
#Pathfinding or Explore all nodes (0/1)<br>
0<br>
#Nodes(Node, X co-ordinate, Y co-ordinate)<br>
A 100 100<br>
B 200 100<br>
C 150 200<br>
D 50 200<br>
#Edges(Outgoing Node, Target Node, Weight)<br>
A B 200<br>
A C 1<br>
C B 2<br>
B C 3<br>
B D 4<br>
C D 2<br>
#Start Node<br>
A<br>
#Goal Node<br>
B<br> 

## Running Tests:
### JUnit tests:
JUnit tests are located in ./src/test/java/uk.ac.aber.cs394.olz1.model.implementation and test for <br>
the Node, Edge and Graph constructions as well as specific tests for BFS, DFS and Dijkstra. <br>
### With Maven installed:
To run all JUnit tests use the following command: <br>
mvn test <br>
To run specific tests (where NameOfTest is the name of the specific test): <br>
mvn  -Dtest=NameOfTest test<br>
### Without Maven installed using the wrapper:
To run all JUnit tests use the following command: <br>
.\mvnw.cmd test <br>
To run specific tests (where NameOfTest is the name of the specific test): <br>
.\mvnw.cmd test -Dtest=NameOfTest test<br>
### System tests:
A test table for user tests can be found as a PDF file in .docs/TestTable/TestTable.pdf <br>

## Known Issues:
<p><strong>Graph Building:</strong><br>
If a graph is hard to read try changing the co-ordinates of the nodes to space them apart. Sometimes when the graph is directed 
the circle arrow-head can make the weight hard to read for Dijkstra as well as when the graph is not directed the weights can
get in the way of other weights if all are on one node. 
</p>




