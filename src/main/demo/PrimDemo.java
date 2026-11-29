package demo;

import graph.AdjacencyListGraph;
import graph.Graph;
import map.Map;
import practice.Prim;

/** A demo of Prim on the chapter's graph of six buildings and seven cables. */
public final class PrimDemo {

  private PrimDemo() {
    // This class should not be instantiated!
  }

  public static void main(String[] args) {
    Graph<Integer> graph = new AdjacencyListGraph<>();
    for (int vertex = 0; vertex <= 5; vertex++) {
      graph.addVertex(vertex);
    }
    addUndirectedEdge(graph, 0, 1, 50);
    addUndirectedEdge(graph, 0, 2, 6);
    addUndirectedEdge(graph, 1, 3, 9);
    addUndirectedEdge(graph, 1, 4, 12);
    addUndirectedEdge(graph, 2, 3, 16);
    addUndirectedEdge(graph, 3, 5, 15);
    addUndirectedEdge(graph, 4, 5, 11);
    System.out.println("edges: 0-1 (50), 0-2 (6), 1-3 (9), 1-4 (12), 2-3 (16), 3-5 (15), 4-5 (11)");

    // Expect 1 -> 3, 2 -> 0, 3 -> 2, 4 -> 1, and 5 -> 4, for a total of 54.0.
    Map<Integer, Integer> predecessor = Prim.search(graph, 0);
    double total = 0.0;
    for (int vertex = 1; vertex <= 5; vertex++) {
      int before = predecessor.get(vertex);
      System.out.println("predecessor of " + vertex + ": " + before);
      total = total + graph.weight(vertex, before);
    }
    System.out.println("total weight of the tree: " + total);
  }

  // Our graphs store an undirected edge as two directed edges, one in each
  // direction.
  private static void addUndirectedEdge(Graph<Integer> graph, int from, int to, double weight) {
    graph.addEdge(from, to, weight);
    graph.addEdge(to, from, weight);
  }
}
