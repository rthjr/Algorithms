import java.util.Scanner;

public class Graph {
    private int[][] matrix;
    private int size;

    public Graph(int size) {
        this.size = size;
        matrix = new int[size][size];
        initializeMatrix();
    }

    // Initialize the matrix with -1
    private void initializeMatrix() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matrix[i][j] = -1;
            }
        }
    }

    // Add an undirected edge
    public void addUndirectedEdge(int source, int destination, int weight) {
        matrix[source][destination] = weight;
        matrix[destination][source] = weight;
    }

    // Add a directed edge
    public void addDirectedEdge(int source, int destination, int weight) {
        matrix[source][destination] = weight;
    }

    // Print the matrix
    public void printGraph() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Search for undirected connections from a node
    public void searchUndirectedConnections(int node) {
        System.out.println("Undirected connections from node " + node + ":");
        for (int i = 0; i < size; i++) {
            if ((matrix[node][i] > -1 && matrix[i][node] > -1) && (matrix[node][i] == matrix[i][node])) {
                System.out.println("Node " + node + " is connected to Node " + i + " with weight " + matrix[node][i]);
            }
        }
    }

    // Search for directed connections from a node
    public void searchDirectedConnections(int node) {
        System.out.println("Directed connections from node " + node + ":");
        for (int i = 0; i < size; i++) {
            if (matrix[node][i] > -1) {
                System.out.println("Node " + node + " has a directed edge to Node " + i + " with weight " + matrix[node][i]);
            }
        }
    }

    public static void main(String[] args) {
        int size = 10;
        Graph graph = new Graph(size);

        // Adding undirected edges
        graph.addUndirectedEdge(0, 3, 3);
        graph.addUndirectedEdge(5, 9, 1);

        // Adding directed edges
        graph.addDirectedEdge(0, 1, 2);
        graph.addDirectedEdge(1, 4, 7);
        graph.addDirectedEdge(1, 3, 4);
        graph.addDirectedEdge(1, 2, 4);
        graph.addDirectedEdge(2, 9, 2);
        graph.addDirectedEdge(2, 5, 2);
        graph.addDirectedEdge(2, 4, 3);
        graph.addDirectedEdge(3, 4, 4);
        graph.addDirectedEdge(4, 8, 8);
        graph.addDirectedEdge(6, 4, 6);
        graph.addDirectedEdge(6, 3, 2);
        graph.addDirectedEdge(7, 5, 3);
        graph.addDirectedEdge(7, 8, 2);
        graph.addDirectedEdge(8, 5, 3);
        graph.addDirectedEdge(8, 2, 6);
        graph.addDirectedEdge(8, 9, 4);
        graph.addDirectedEdge(9, 7, 1);

        graph.printGraph();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the node to search for undirected connections:");
        int undirectedNode = scanner.nextInt();
        graph.searchUndirectedConnections(undirectedNode);

        System.out.println("Enter the node to search for directed connections:");
        int directedNode = scanner.nextInt();
        graph.searchDirectedConnections(directedNode);

        scanner.close();
    }
}
