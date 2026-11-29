package practice;

import adaptiveheap.AdaptivePriorityQueue;
import adaptiveheap.IndexedArrayHeap;
import graph.Graph;
import map.HashMap;
import map.Map;
import set.HashSet;
import set.Set;

/** Practice problem: Prim's algorithm with a priority queue of vertices. */
public final class Prim {

  private Prim() {
    // This class should not be instantiated!
  }

  // Returns a map from every vertex of graph other than start to its
  // predecessor in a minimum spanning tree. Assumes graph is not null, not
  // empty, undirected, weighted, and connected, and start is a vertex of graph.
  public static <V> Map<V, V> search(Graph<V> graph, V start) {
    Map<V, Double> cost = new HashMap<>();
    Map<V, V> predecessor = new HashMap<>();
    Set<V> tree = new HashSet<>();
    AdaptivePriorityQueue<V, Double> frontier = new IndexedArrayHeap<>();

    for (V vertex : graph.vertices()) {
      cost.put(vertex, Double.POSITIVE_INFINITY);
    }
    cost.put(start, 0.0);
    frontier.add(start, 0.0);

    while (frontier.size() > 0) {
      V vertex = frontier.peek();
      frontier.remove();
      tree.add(vertex);

      for (V neighbor : graph.neighbors(vertex)) {
        if (tree.contains(neighbor)) {
          continue;
        }
        double weight = graph.weight(vertex, neighbor);
        if (weight < cost.get(neighbor)) {
          cost.put(neighbor, weight);
          predecessor.put(neighbor, vertex);
          if (frontier.contains(neighbor)) {
            frontier.changePriority(neighbor, weight);
          } else {
            frontier.add(neighbor, weight);
          }
        }
      }
    }
    return predecessor;
  }
}
