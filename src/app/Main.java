package app;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();

        System.out.println("Adding Vertices");
        graph.addVertex(1);
        graph.addVertex(2);
        graph.addVertex(3);
        graph.addVertex(4);
        graph.addVertex(5);
        graph.addVertex(1);

        System.out.println("\n Adding Edges");
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        graph.addEdge(3, 4);
        graph.addEdge(4, 5);
        graph.addEdge(1, 99);

        graph.printGraph();

        System.out.println(" Checking Vertices ");
        System.out.println("Has vertex 3: " + graph.hasVertex(3));
        System.out.println("Has vertex 99: " + graph.hasVertex(99));

        System.out.println("\n Checking Edges ");
        System.out.println("Has edge 1-2: " + graph.hasEdge(1, 2));
        System.out.println("Has edge 2-3: " + graph.hasEdge(2, 3));
        System.out.println("Has edge 4-5: " + graph.hasEdge(4, 5));

        System.out.println("\n Removing Edge 1-2 ");
        graph.removeEdge(1, 2);
        System.out.println("Has edge 1-2 after removal: " + graph.hasEdge(1, 2));
        graph.removeEdge(1, 2);

        graph.printGraph();

        System.out.println(" Removing Vertex 4 ");
        graph.removeVertex(4);
        graph.removeVertex(99);

        graph.printGraph();

        System.out.println(" Final Vertex Checks ");
        System.out.println("Has vertex 4: " + graph.hasVertex(4));
        System.out.println("Has vertex 5: " + graph.hasVertex(5));
        System.out.println("Has edge 3-4 after vertex 4 removed: " + graph.hasEdge(3, 4));
    }
}


