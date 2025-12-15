package DataStructures.Graph;

public class Main {
        public static void main(String[] args) {
            Graph graph = new Graph();

            // 🔸 Düğümler
            graph.addVertex("A");
            graph.addVertex("B");
            graph.addVertex("C");
            graph.addVertex("D");
            graph.addVertex("E");

            // 🔸 Kenarlar
            graph.addEdge("A", "B");
            graph.addEdge("A", "C");
            graph.addEdge("B", "D");
            graph.addEdge("C", "E");
            graph.addEdge("D", "E");

            graph.printGraph();

            // 🔸 Traversallar
            graph.BFS("A"); // Katman katman dolaşır
            graph.DFS("A"); // Derine iner
        }
    }

