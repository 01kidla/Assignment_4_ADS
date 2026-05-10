public class Experiment {

    public void runTraversals(Graph g) {

        System.out.println("BFS Traversal:");
        long bfsStart = System.nanoTime();

        g.bfs(0);

        long bfsEnd = System.nanoTime();

        System.out.println("BFS Time: " + (bfsEnd - bfsStart) + " ns");

        System.out.println();

        System.out.println("DFS Traversal:");
        long dfsStart = System.nanoTime();

        g.dfs(0);

        long dfsEnd = System.nanoTime();

        System.out.println("DFS Time: " + (dfsEnd - dfsStart) + " ns");

        System.out.println("--------------------------------");
    }

    public void runMultipleTests() {

        Graph small = createGraph(10);
        Graph medium = createGraph(30);
        Graph large = createGraph(100);

        System.out.println("SMALL GRAPH");
        runTraversals(small);

        System.out.println("MEDIUM GRAPH");
        runTraversals(medium);

        System.out.println("LARGE GRAPH");
        runTraversals(large);
    }

    public void printResults() {
        System.out.println("Experiments completed.");
    }

    private Graph createGraph(int size) {

        Graph g = new Graph();

        for (int i = 0; i < size; i++) {
            g.addVertex(new Vertex(i));
        }

        for (int i = 0; i < size - 1; i++) {
            g.addEdge(i, i + 1);
        }

        for (int i = 0; i < size - 2; i++) {
            g.addEdge(i, i + 2);
        }

        return g;
    }
}