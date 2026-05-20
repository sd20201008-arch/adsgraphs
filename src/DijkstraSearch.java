import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class DijkstraSearch<V> extends Search<V> {
    private Map<Vertex<V>, Double> distTo;
    private PriorityQueue<Node> pq;

    // Helper wrapper class for PriorityQueue element comparisons
    private class Node implements Comparable<Node> {
        Vertex<V> vertex;
        double distance;

        Node(Vertex<V> vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }

        @Override
        public int compareTo(Node other) {
            return Double.compare(this.distance, other.distance);
        }
    }

    public DijkstraSearch(WeightedGraph<V> graph, Vertex<V> source) {
        super(source);
        distTo = new HashMap<>();
        pq = new PriorityQueue<>();

        for (Vertex<V> v : graph.getVertices()) {
            distTo.put(v, Double.POSITIVE_INFINITY);
        }
        distTo.put(source, 0.0);

        pq.add(new Node(source, 0.0));
        edgeTo.put(source, null);

        while (!pq.isEmpty()) {
            Node minNode = pq.poll();
            Vertex<V> v = minNode.vertex;

            if (marked.contains(v)) continue;
            marked.add(v);

            relax(v);
        }
    }

    private void relax(Vertex<V> v) {
        for (Map.Entry<Vertex<V>, Double> entry : v.getAdjacentVertices().entrySet()) {
            Vertex<V> w = entry.getKey();
            double weight = entry.getValue();

            if (distTo.get(w) > distTo.get(v) + weight) {
                distTo.put(w, distTo.get(v) + weight);
                edgeTo.put(w, v);
                pq.add(new Node(w, distTo.get(w)));
            }
        }
    }

    public double getDistanceTo(Vertex<V> v) {
        return distTo.getOrDefault(v, Double.POSITIVE_INFINITY);
    }
}