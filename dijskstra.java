import java.util.*;
public class dijskstra {
    static final int INF = 9999;
    static final int V = 5;
    static int minDistance(int[] dist, boolean[] visited) {
        int min = INF, index = -1;
        for (int i = 0; i < V; i++) {
            if (!visited[i] && dist[i] < min) {
                min = dist[i];
                index = i;
            }
        }
        return index;
    }
    static void printPath(int[] parent, int dest) {
        if (dest == -1)
            return;

        printPath(parent, parent[dest]);
        System.out.print(dest + " ");
    }
    static void dijkstra(int[][] graph, int src, int dest) {
        int[] dist = new int[V];
        boolean[] visited = new boolean[V];
        int[] parent = new int[V];

        for (int i = 0; i < V; i++) {
            dist[i] = INF;
            parent[i] = -1;
        }
        dist[src] = 0;
        for (int count = 0; count < V - 1; count++) {
            int u = minDistance(dist, visited);
            if (u == -1) break;
            visited[u] = true;
            for (int v = 0; v < V; v++) {
                if (!visited[v] && graph[u][v] != 0 &&
                        dist[u] + graph[u][v] < dist[v]) 
                {
                    dist[v] = dist[u] + graph[u][v];
                    parent[v] = u;
                }
            }
        }
        if (dist[dest] == INF) {
            System.out.println("No path exists from " + src + " to " + dest);
            return;
        }
        System.out.println("Shortest distance from " + src + " to " + dest + " is: " + dist[dest]);
        System.out.print("Path: ");
        printPath(parent, dest);
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] graph = {
                {0, 10, 0, 5, 0},
                {0, 0, 1, 2, 0},
                {0, 0, 0, 0, 4},
                {0, 3, 9, 0, 2},
                {7, 0, 6, 0, 0}
        };
        System.out.print("Enter source (0-4): ");
        int src = sc.nextInt();
        System.out.print("Enter destination (0-4): ");
        int dest = sc.nextInt();
        dijkstra(graph, src, dest);
    }
}