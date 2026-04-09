import java.util.Scanner;
public class undirectedgraph {
static final int MAX=10;
static int[][] adjMatrix=new int[MAX][MAX];
static void addEdge(int u,int v){
        adjMatrix[u][v]=1;
        adjMatrix[v][u]=1;
    }
        static void printGraph(int vertices){
        System.out.println("Adjacency Matrix:");
        for(int i=0;i<vertices;i++){
            for(int j=0;j<vertices;j++){
                System.out.print(adjMatrix[i][j]+" ");
            }
            System.out.println();
    }
}    
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int vertices,edges;
    int u,v;
    System.out.print("Enter number of vertices: ");
    vertices=sc.nextInt();
    System.out.print("Enter number of edges: ");
    edges=sc.nextInt();
    for(int i=0;i<edges;i++){
        System.out.println("Enter edge (u v): ");
        u=sc.nextInt();
        v=sc.nextInt();
        addEdge(u,v);
    }
    printGraph(vertices);
}
}