import java.util.Scanner;
public class DFS {//depth first search algorithm for graph traversal
    static int MAX = 10;
    static int[][] adjMatrix = new int[MAX][MAX]; 
    static boolean[] visited = new boolean[MAX];  
    static int n;   
    static void DFS(int vertex) {
        System.out.print(vertex + " ");
        visited[vertex] = true; 
        for (int i = 0; i < n; i++) {
            if (adjMatrix[vertex][i] == 1 && !visited[i]) {
                DFS(i); 
            }
        }
    }   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of vertices: ");
        n = sc.nextInt();
        System.out.print("Enter number of edges: ");
        int edges = sc.nextInt();
        for (int i = 0; i < n; i++) {
            visited[i] = false;
            for (int j = 0; j < n; j++) {
                adjMatrix[i][j] = 0;
            }
        }
        for (int i = 0; i < edges; i++) {
            System.out.print("Enter edge (u v): ");
            int u = sc.nextInt();
            int v = sc.nextInt();
            adjMatrix[u][v] = 1;
            adjMatrix[v][u] = 1; 
        }
        System.out.print("DFS Traversal starting from vertex 0: ");
        DFS(0);
        sc.close();
    }
}/*explanation of the code
 * This program implements the Depth-First Search (DFS) algorithm for traversing a graph.
 * It uses an adjacency matrix to represent the graph and a boolean array to track visited vertices.
 * The DFS function recursively visits all unvisited neighbors of a vertex.
 */