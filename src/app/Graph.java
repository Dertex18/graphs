package app;

import java.util.*;

public class Graph {
    private Map<Integer, Set<Integer>> adjacencyList;

    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    public void addVertex(int vertex) {
        if (adjacencyList.containsKey(vertex)) {
            System.out.println("Vertex " + vertex + " already exists.");
            return;
        }
        adjacencyList.put(vertex, new HashSet<>());
        System.out.println("Vertex " + vertex + " added.");
    }

    public void addEdge(int source, int destination) {
        if (!adjacencyList.containsKey(source)) {
            System.out.println("Vertex " + source + " does not exist.");
            return;
        }
        if (!adjacencyList.containsKey(destination)) {
            System.out.println("Vertex " + destination + " does not exist.");
            return;
        }
        adjacencyList.get(source).add(destination);
        adjacencyList.get(destination).add(source);
        System.out.println("Edge added between " + source + " and " + destination + ".");
    }

    public void removeVertex(int vertex) {
        if (!adjacencyList.containsKey(vertex)) {
            System.out.println("Vertex " + vertex + " does not exist.");
            return;
        }
        for (int neighbor : adjacencyList.get(vertex)) {
            adjacencyList.get(neighbor).remove(vertex);
        }
        adjacencyList.remove(vertex);
        System.out.println("Vertex " + vertex + " removed.");
    }

    public void removeEdge(int source, int destination) {
        if (!adjacencyList.containsKey(source) || !adjacencyList.containsKey(destination)) {
            System.out.println("One or both vertices do not exist.");
            return;
        }
        if (!adjacencyList.get(source).contains(destination)) {
            System.out.println("Edge between " + source + " and " + destination + " does not exist.");
            return;
        }
        adjacencyList.get(source).remove(destination);
        adjacencyList.get(destination).remove(source);
        System.out.println("Edge removed between " + source + " and " + destination + ".");
    }

    public boolean hasVertex(int vertex) {
        return adjacencyList.containsKey(vertex);
    }

    public boolean hasEdge(int source, int destination) {
        if (!adjacencyList.containsKey(source) || !adjacencyList.containsKey(destination)) {
            return false;
        }
        return adjacencyList.get(source).contains(destination);
    }

    public void printGraph() {
        System.out.println("\nCurrent graph state:");
        for (Map.Entry<Integer, Set<Integer>> entry : adjacencyList.entrySet()) {
            System.out.println("Vertex " + entry.getKey() + " -> " + entry.getValue());
        }
        System.out.println();
    }
}
//for pr