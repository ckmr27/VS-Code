import java.util.*;
public class Factorial_Recursion {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number:");
        int n=sc.nextInt();
        System.out.println("Factorial of " + n + " is:");
        System.out.println(fact(n));
    }
    public static int fact(int n){
        if(n==0||n==1){
            return 1;
        }
        return n*fact(n-1);
    }
}
/*
Recursion is a programming technique where a function calls itself in order to solve a problem. 
In the case of calculating the factorial of a number, the function `fact` calls itself with 
a smaller value until it reaches the base case.
Recursion tree  fact(5):
fact(5)
  |
  → 5 * fact(4)
          |
          → 4 * fact(3)
                  |
                  → 3 * fact(2)
                          |
                          → 2 * fact(1)
                                  |
                                  → 1  (base case) 
this recursion is done until the base case is reached, which is when n is 0 or 1.
 At each step, the function multiplies n by the result of fact(n-1) until it reaches the base case, 
where it returns 1. The final result is the factorial of the original number n.
*/