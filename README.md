## Name
CS39440 Major Project olz1 - Algorithm Visualiser Framework.
## Description
This is the repository for the Major Project - Algorithm Visualiser Framework.
## Instructions 
<p><strong>Loading of graph and creating a graph file: </strong><br>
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
Example: <br>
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
B<br> </p>

<p><strong>Running The Project:</strong></p><br>
