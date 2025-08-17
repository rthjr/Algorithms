import java.util.*;

public class BreadthFirstSearch {
    private List<Integer>[] graph;
    private boolean[] visited;

    @SuppressWarnings("unchecked")
    public BreadthFirstSearch(int numNodes) {
        // Initialize the graph with adjacency lists
        graph = new ArrayList[numNodes + 1];
        for (int i = 1; i <= numNodes; i++) {
            graph[i] = new ArrayList<>();
        }

        // Directed edges
        addEdge(4, 5);
        addEdge(5, 4);
        addEdge(3, 5);
        addEdge(5, 3);
        addEdge(5, 6);
        addEdge(6, 5);
        addEdge(2, 3);
        addEdge(3, 2);

        // Undirected edges
        addEdge(1, 2);
        addEdge(1, 3);
        addEdge(1, 4);
        addEdge(3, 6);

        // Initialize visited array
        visited = new boolean[numNodes + 1];
    }

    private void addEdge(int src, int dest) {
        graph[src].add(dest);
    }

    public boolean bfs(int start, int goal) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.println("Visiting node: " + current);

            if (current == goal) {
                System.out.println("Found goal node: " + goal);
                return true;
            }

            if (!visited[current]) {
                visited[current] = true;
                for (int neighbor : graph[current]) {
                    if (!visited[neighbor] && !queue.contains(neighbor)) {
                        queue.add(neighbor);
                    }
                }
            }
        }

        System.out.println("Goal node: " + goal + " not found.");
        return false;
    }

    public static void main(String[] args) {
        int numNodes = 6; // Adjust the number of nodes based on the graph
        BreadthFirstSearch bfs = new BreadthFirstSearch(numNodes);
        int startNode = 1;
        int goalNode = 7;

        boolean found = bfs.bfs(startNode, goalNode);
        System.out.println("BFS result: " + found);
    }
}
