public class kruskal {
    public static void main(String[] args) {
        int graph[][] = {
            {0,4,3},
            {4,0,2},
            {3,2,0}
        };
        int V = 3;
        int parent[] = new int[V];
        for(int i=0;i<V;i++){
            parent[i] = i;
        }
        System.out.println("Edge  Weight");
        for(int count=0; count<V-1; ) 
        {
            int min = Integer.MAX_VALUE;
            int a = -1, b = -1;
            for(int i=0;i<V;i++) 
            {
                for(int j=0;j<V;j++) 
                {
                    if(find(parent,i) != find(parent,j) && graph[i][j] != 0) {
                        if(graph[i][j] < min) {
                            min = graph[i][j];
                            a = i;
                            b = j;
                        }
                    }
                }
            }
            union(parent,a,b);
            System.out.println(a + " - " + b + "   " + min);
            count++;
        }
    }
    static int find(int parent[], int i) {
        while(parent[i] != i){
            i = parent[i];
        }
        return i;
    }
    static void union(int parent[], int a, int b) {
        int x = find(parent,a);
        int y = find(parent,b);
        parent[x] = y;
    }
}