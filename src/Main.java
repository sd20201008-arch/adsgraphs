public class Main {
    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>();

        // Create Vertices
        Vertex<String> vA = new Vertex<>("A");
        Vertex<String> vB = new Vertex<>("B");
        Vertex<String> vC = new Vertex<>("C");
        Vertex<String> vD = new Vertex<>("D");

        // Build Graph Connections
        graph.addEdge(vA, vB, 5.0);
        graph.addEdge(vA, vC, 2.0);
        graph.addEdge(vC, vB, 1.0); // Path A -> C -> B takes weight (2 + 1 = 3), shorter than direct A -> B (5)
        graph.addEdge(vB, vD, 4.0);
        graph.addEdge(vC, vD, 9.0);

        System.out.println("--- Testing Breadth First Search (Shortest Hop Count) ---");
        BreadthFirstSearch<String> bfs = new BreadthFirstSearch<>(graph, vA);
        System.out.println("BFS Path to D: " + bfs.pathTo(vD));
        // Expected BFS Path: [A, B, D] or [A, C, D] (Fewest nodes traversed)

        System.out.println("\n--- Testing Dijkstra Search (Shortest Cumulative Weight) ---");
        DijkstraSearch<String> dijkstra = new DijkstraSearch<>(graph, vA);
        System.out.println("Dijkstra Path to D: " + dijkstra.pathTo(vD));
        System.out.println("Total Cost to D: " + dijkstra.getDistanceTo(vD));
        // Expected Dijkstra Path: [A, C, B, D]
        // Total Cost: 2.0 + 1.0 + 4.0 = 7.0
    }
}
