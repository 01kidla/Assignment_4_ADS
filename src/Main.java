public class Main {

  public static void main(String[] args) {

    Graph graph = new Graph();

    for (int i = 0; i < 10; i++) {
      graph.addVertex(new Vertex(i));
    }

    graph.addEdge(0, 1);
    graph.addEdge(0, 2);
    graph.addEdge(1, 3);
    graph.addEdge(1, 4);
    graph.addEdge(2, 5);
    graph.addEdge(2, 6);
    graph.addEdge(3, 7);
    graph.addEdge(4, 8);
    graph.addEdge(5, 9);

    System.out.println("GRAPH STRUCTURE");
    graph.printGraph();

    System.out.println();

    Experiment experiment = new Experiment();

    experiment.runTraversals(graph);

    experiment.runMultipleTests();

    experiment.printResults();
  }
}