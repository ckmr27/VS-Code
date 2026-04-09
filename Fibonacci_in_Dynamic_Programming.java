import java.util.*;
public class Fibonacci_in_Dynamic_Programming {
 public static void main(String []args)  {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int dp[]=new int [n];
    Arrays.fill(dp,-1);
 } 
 public static int fib(int n,int dp[]){
    if(n==0||n==1){
        return n;
    }
    if(dp[n]!=-1){
        return dp[n];
    }
    dp[n]=fib(n-1,dp)+fib(n-2,dp);
    return dp[n];
 }
}
