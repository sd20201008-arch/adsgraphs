import java.util.ArrayList;
import java.util.List;

public class WeightedGraph<V> {
    private List<Vertex<V>> vertices;

    public WeightedGraph() {
        this.vertices = new ArrayList<>();
    }

    public void addVertex(Vertex<V> vertex) {
        if (!vertices.contains(vertex)) {
            vertices.add(vertex);
        }
    }

    public void addEdge(Vertex<V> source, Vertex<V> dest, double weight) {
        addVertex(source);
        addVertex(dest);
        source.addAdjacentVertex(dest, weight);
        // Uncomment the line below if your graph is undirected:
        // dest.addAdjacentVertex(source, weight);
    }

    public List<Vertex<V>> getVertices() {
        return vertices;
    }
}
