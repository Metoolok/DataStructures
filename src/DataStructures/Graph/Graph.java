package DataStructures.Graph;
    import java.util.*;

    class Graph {
        private Map<String, List<String>> adjList = new HashMap<>();

        // 🔹 Düğüm ekle
        public void addVertex(String vertex) {
            adjList.putIfAbsent(vertex, new ArrayList<>());
        }

        // 🔹 Kenar ekle (yönsüz graph)
        public void addEdge(String v1, String v2) {
            adjList.get(v1).add(v2);
            adjList.get(v2).add(v1);
        }

        // 🔹 BFS (Breadth-First Search)
        public void BFS(String start) {
            Set<String> visited = new HashSet<>();
            Queue<String> queue = new LinkedList<>();

            visited.add(start);
            queue.add(start);

            System.out.print("BFS: ");

            while (!queue.isEmpty()) {
                String vertex = queue.poll();
                System.out.print(vertex + " ");

                for (String neighbor : adjList.get(vertex)) {
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        queue.add(neighbor);
                    }
                }
            }
            System.out.println();
        }

        // 🔹 DFS (Depth-First Search)
        public void DFS(String start) {
            Set<String> visited = new HashSet<>();
            System.out.print("DFS: ");
            DFSRecursive(start, visited);
            System.out.println();
        }

        private void DFSRecursive(String vertex, Set<String> visited) {
            visited.add(vertex);
            System.out.print(vertex + " ");
            for (String neighbor : adjList.get(vertex)) {
                if (!visited.contains(neighbor)) {
                    DFSRecursive(neighbor, visited);
                }
            }
        }

        // 🔹 Grafı göster
        public void printGraph() {
            System.out.println("Graph (Adjacency List):");
            for (String vertex : adjList.keySet()) {
                System.out.println(vertex + " -> " + adjList.get(vertex));
            }
        }
    }

