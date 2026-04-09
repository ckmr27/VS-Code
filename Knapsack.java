import java.util.Scanner;
public class Knapsack {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n,W;
    System.out.print("Enter number of items: ");
    n = sc.nextInt();
    int [] val=new int [n];
    int [] wt=new int [n];
    for(int i=0;i<n;i++) {
        System.out.print("Enter value and weight of item "+(i+1)+": ");
        val[i] = sc.nextInt();
        wt[i] = sc.nextInt();
    }
    System.out.print("Enter capacity of knapsack: ");
    W = sc.nextInt();
    int [] dp=new int [W+1];
    for(int i=0;i<=W;i++) {
        dp[i]=0;
    }
    for(int i=0;i<n;i++) {
        for(int w=W;w>=wt[i];w--) {
            if(dp[w]<dp[w-wt[i]]+val[i]) {
                dp[w]=dp[w-wt[i]]+val[i];
            }
}
    }
    System.out.println("Maximum value in Knapsack = "+dp[W]);
    sc.close();    
}
}
/* Knapsack Problem Solution 
explanation: This is a dynamic programming solution to the 0/1 Knapsack problem. 
It uses a 1D array to store the maximum value that can be obtained with a given weight capacity. */