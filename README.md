# Minimum Spanning Trees — Practice

One practice problem on minimum spanning trees: Prim's algorithm with an adaptive priority queue of vertices as the frontier, in the way Dijkstra's algorithm keeps its frontier. The solution takes a `Graph<V>` and a start vertex, returns the predecessor map, and has a JUnit suite.

## Prerequisites

- JDK 17+ (JUnit 6 requires it).
- The JUnit jar is already vendored in `lib/`; there is nothing to download.

## Repository layout

```plaintext
code/
  README.md
  .gitignore
  lib/
    junit-platform-console-standalone-6.1.0.jar
  src/
    main/
      graph/
        Graph.java                    # unchanged copy of the Graph ADT
        AdjacencyListGraph.java       # unchanged copy of the implementation from the chapter on graphs
      set/
        Set.java                      # unchanged copy of the course Set ADT
        HashSet.java                  # a hash set with separate chaining, copied from the chapter on separate chaining
      map/
        Map.java                      # unchanged copy of the course Map ADT
        HashMap.java                  # unchanged copy of the course hash table
      adaptiveheap/
        AdaptivePriorityQueue.java    # unchanged copy of the AdaptivePriorityQueue ADT
        IndexedArrayHeap.java         # the heap from the chapter on adaptive priority queues, with a HashMap index map
      shortestpath/
        Dijkstra.java                 # the chapter's Dijkstra, returning the predecessor map
      practice/
        Prim.java                     # Prim's algorithm with a priority queue of vertices
      demo/
        PrimDemo.java
    test/
      practice/
        PrimTest.java
  scripts/
    test.sh                           # compile and run the JUnit tests
    run.sh                            # compile and run one demo
```

## How to compile and run

- `scripts/test.sh` — compiles everything and runs the full JUnit suite.
- `scripts/test.sh practice.PrimTest` — compiles everything and runs only that test class.
- `scripts/run.sh demo.PrimDemo` — compiles everything and runs the demo.

## Contents

- `practice.Prim` — `search`, which keeps the cost of attaching each vertex, the set of vertices in the tree, and an adaptive priority queue of vertices as the frontier. It records the predecessor of a vertex each time its cost drops, and returns the predecessor map.
- `practice.PrimTest` — the tests for the problem.
- `demo.PrimDemo` — the demo, on the chapter's graph.
- `shortestpath.Dijkstra` — the method on the problem page: the chapter's Dijkstra, recording the predecessor on each successful relaxation and returning the predecessor map. It is given for comparison, and `Prim.search` has the same signature.
- `graph.Graph<V>` and `graph.AdjacencyListGraph<V>` — unchanged copies of the classes from the chapter on graphs.
- `adaptiveheap.AdaptivePriorityQueue<T, P>` and `adaptiveheap.IndexedArrayHeap<T, P>` — the priority queue from the chapter on adaptive priority queues. The index map is a `HashMap` instead of a `TreeMap`, so the items need no ordering. `Dijkstra` and `Prim` keep their frontier in one.
- `set` and `map` — unchanged copies of the course's set and map, which the graph, `Dijkstra`, and `Prim` are built on.
