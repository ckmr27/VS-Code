import java.util.Scanner;
public class example{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int MAX=10;
        int [][]adjMatrix=new int[MAX][MAX];
        boolean[] visited =new boolean[MAX];
        int queue[] = new int[MAX];
        int front=0,rear=0;
        System.out.print("Enter number of vertices: ");
        int n=sc.nextInt();
        System.out.println("Enter the number of edges: ");
        int edges=sc.nextInt();
        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++)
                adjMatrix[i][j]=0;
        for(int i=0;i<edges;i++){
            System.out.println("Enter edge(u v): ");
            int u=sc.nextInt();
            int v=sc.nextInt();
            adjMatrix[u][v]=1;
            adjMatrix[v][u]=1;
        }
        System.out.println("BFS Traversal starting from vertex 0:");
        visited[0]=true;
        queue[rear++]=0;
        while(front<rear){
            int current=queue[front++];
            System.out.print(current+" ");
            for(int i=0;i<n;i++){
                if(adjMatrix[current][i]==1 && !visited[i]){
                    visited[i]=true;
                    queue[rear++]=i;
                }

            }
        }
    }
}