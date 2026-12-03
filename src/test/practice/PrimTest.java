package practice;

import graph.AdjacencyListGraph;
import graph.Graph;
import map.Map;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/** Tests for Prim's algorithm with a priority queue of vertices. */
public class PrimTest {

  @Test
  public void loneVertexHasNoPredecessors() {
    int[][] edges = {};
    assertEquals(0, search(undirected(1, edges), 0).size());
  }

  @Test
  public void oneEdgeAttachesTheOtherVertexToTheStart() {
    int[][] edges = {{0, 1, 4}};
    assertEquals(0, search(undirected(2, edges), 0).get(1));
  }

  @Test
  public void largeWeightStillAttachesTheVertex() {
    int[][] edges = {{0, 1, 1000000}};
    assertEquals(0, search(undirected(2, edges), 0).get(1));
  }

  @Test
  public void startHasNoPredecessor() {
    assertFalse(search(exampleGraph(), 0).containsKey(0));
  }

  @Test
  public void everyOtherVertexHasAPredecessor() {
    assertEquals(5, search(exampleGraph(), 0).size());
  }

  @Test
  public void cheaperEdgeIntoAVertexWins() {
    // 2 is first reached from 0 at 5, then from 1 at 2.
    int[][] edges = {{0, 1, 1}, {0, 2, 5}, {1, 2, 2}};
    assertEquals(1, search(undirected(3, edges), 0).get(2));
  }

  @Test
  public void costlierEdgeIntoAVertexLoses() {
    // 2 is first reached from 0 at 2, then from 1 at 10.
    int[][] edges = {{0, 1, 1}, {0, 2, 2}, {1, 2, 10}};
    assertEquals(0, search(undirected(3, edges), 0).get(2));
  }

  @Test
  public void weightOfOneEdgeDecidesNotThePathCost() {
    // The edge 1 - 2 weighs less than the edge 0 - 2, but the path 0 -> 1 -> 2
    // costs more than the edge 0 - 2.
    int[][] edges = {{0, 1, 3}, {1, 2, 3}, {0, 2, 5}};
    assertEquals(1, search(undirected(3, edges), 0).get(2));
  }

  @Test
  public void vertexInTheTreeKeepsItsPredecessor() {
    // 1 joins the tree at 5. The edge from 2 back to 1 weighs only 1, but 1 is
    // already in the tree.
    int[][] edges = {{0, 1, 5}, {1, 2, 1}};
    assertEquals(0, search(undirected(3, edges), 0).get(1));
  }

  @Test
  public void exampleGraphGivesTheMapFromTheNotes() {
    Map<Integer, Integer> predecessor = search(exampleGraph(), 0);
    assertEquals("1->3 2->0 3->2 4->1 5->4", describe(predecessor, 0, 5));
  }

  @Test
  public void exampleTreeCosts63() {
    Graph<Integer> graph = exampleGraph();
    assertEquals(63.0, totalWeight(graph, search(graph, 0)));
  }

  @Test
  public void anyStartGivesATreeOfTheSameCost() {
    Graph<Integer> graph = exampleGraph();
    assertEquals(63.0, totalWeight(graph, search(graph, 5)));
  }

  @Test
  public void fractionalWeightsWork() {
    Graph<Integer> graph = new AdjacencyListGraph<>();
    graph.addVertex(0);
    graph.addVertex(1);
    graph.addVertex(2);
    addUndirectedEdge(graph, 0, 1, 0.5);
    addUndirectedEdge(graph, 1, 2, 1.25);
    addUndirectedEdge(graph, 0, 2, 1.5);
    assertEquals(1.75, totalWeight(graph, search(graph, 0)));
  }

  @Test
  public void stringVerticesWork() {
    Graph<String> graph = new AdjacencyListGraph<>();
    graph.addVertex("Library");
    graph.addVertex("Gym");
    graph.addEdge("Library", "Gym", 3.0);
    graph.addEdge("Gym", "Library", 3.0);
    assertEquals("Library", search(graph, "Library").get("Gym"));
  }

  // Calls the solution.
  private static <V> Map<V, V> search(Graph<V> graph, V start) {
    return Prim.search(graph, start);
  }

  // Builds an undirected graph on the vertices 0 through vertexCount - 1,
  // adding each edge {from, to, w} as an edge between from and to of weight w.
  private static Graph<Integer> undirected(int vertexCount, int[][] edges) {
    Graph<Integer> graph = new AdjacencyListGraph<>();
    for (int vertex = 0; vertex < vertexCount; vertex++) {
      graph.addVertex(vertex);
    }
    for (int[] edge : edges) {
      addUndirectedEdge(graph, edge[0], edge[1], edge[2]);
    }
    return graph;
  }

  // Builds the chapter's graph: six vertices and seven edges.
  private static Graph<Integer> exampleGraph() {
    int[][] edges = {
      {0, 1, 25}, {0, 2, 6}, {1, 3, 9}, {1, 4, 30},
      {2, 3, 7}, {3, 5, 35}, {4, 5, 11}
    };
    return undirected(6, edges);
  }

  // Our graphs store an undirected edge as two directed edges, one in each
  // direction.
  private static void addUndirectedEdge(Graph<Integer> graph, int from, int to, double weight) {
    graph.addEdge(from, to, weight);
    graph.addEdge(to, from, weight);
  }

  // Returns the total weight of the edges between each vertex and its
  // predecessor.
  private static <V> double totalWeight(Graph<V> graph, Map<V, V> predecessor) {
    double total = 0.0;
    for (Map.Entry<V, V> entry : predecessor.entries()) {
      total = total + graph.weight(entry.key(), entry.value());
    }
    return total;
  }

  // Writes the predecessor of each vertex from first + 1 through last, in
  // order, as "vertex->predecessor" separated by spaces.
  private static String describe(Map<Integer, Integer> predecessor, int first, int last) {
    String text = "";
    for (int vertex = first + 1; vertex <= last; vertex++) {
      if (vertex > first + 1) {
        text = text + " ";
      }
      text = text + vertex + "->" + predecessor.get(vertex);
    }
    return text;
  }
}
