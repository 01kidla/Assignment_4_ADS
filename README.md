# Assignment 4: Graph Traversal and Representation System

## Program Description

This program implements a graph traversal system in Java using an adjacency list.  
The project demonstrates:
- Graph creation using vertices and edges
- Breadth-First Search (BFS)
- Depth-First Search (DFS)
- Performance comparison for different graph sizes

---

## Vertex.java
Represents a graph vertex (node).  
Stores the vertex ID.
![Снимок экрана 2026-05-10 194454.png](%D0%A1%D0%BD%D0%B8%D0%BC%D0%BE%D0%BA%20%D1%8D%D0%BA%D1%80%D0%B0%D0%BD%D0%B0%202026-05-10%20194454.png)

---

## Edge.java
Represents a connection between two vertices.  
Stores source and destination vertices.
![Снимок экрана 2026-05-10 194459.png](%D0%A1%D0%BD%D0%B8%D0%BC%D0%BE%D0%BA%20%D1%8D%D0%BA%D1%80%D0%B0%D0%BD%D0%B0%202026-05-10%20194459.png)

---

## Graph.java
Main graph class.

Responsibilities:
- Store graph using adjacency list
- Add vertices and edges
- Print graph structure
- Implement BFS traversal
- Implement DFS traversal
![Снимок экрана 2026-05-10 194504.png](%D0%A1%D0%BD%D0%B8%D0%BC%D0%BE%D0%BA%20%D1%8D%D0%BA%D1%80%D0%B0%D0%BD%D0%B0%202026-05-10%20194504.png)

---

## Experiment.java
Handles graph experiments and performance testing.

Responsibilities:
- Create graphs of different sizes
- Run BFS and DFS
- Measure execution time
![Снимок экрана 2026-05-10 194512.png](%D0%A1%D0%BD%D0%B8%D0%BC%D0%BE%D0%BA%20%D1%8D%D0%BA%D1%80%D0%B0%D0%BD%D0%B0%202026-05-10%20194512.png)

---

## Main.java
Program entry point.

Responsibilities:
- Create graph
- Add vertices and edges
- Run traversals
- Start experiments
![Снимок экрана 2026-05-10 194447.png](%D0%A1%D0%BD%D0%B8%D0%BC%D0%BE%D0%BA%20%D1%8D%D0%BA%D1%80%D0%B0%D0%BD%D0%B0%202026-05-10%20194447.png)

---

# What I Learned

This assignment helped me understand how graph traversal algorithms work and how graphs are represented using adjacency lists.

I learned the difference between BFS and DFS, how recursion and queues work in traversal algorithms, and how graph size affects performance.