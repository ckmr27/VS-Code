/*
Decrease and Conquer:
Decrease and Conquer is an algorithm design technique in which a problem 
is solved by:
1)Reducing the problem size into a smaller problem of the 
same type
2)Solving the smaller problem
3)Extending the solution to obtain the solution of the original
problem

Explanation
Instead of solving the entire problem at once, we:
 a)Reduce the input size step by step
 b)Solve the smaller problem
 c)Use that result to build the final answer

So the idea is:
Big problem → Smaller problem → Final solution

Types of Decrease and Conquer
1)Decrease by 1
Reduce the problem by one element each time
Example: Insertion Sort
2)Decrease by a constant factor
Reduce the problem size by half
Example: Binary Search
3)Variable size decrease
Problem size reduces by different amounts each time
Example: Euclid’s algorithm
*/
public class DecreaseConquer {
    // function to find factorial
    static int factorial(int n) {
        // base case
        if (n == 1)
            return 1;
        // decrease and conquer
        return n * factorial(n - 1);
    }
    public static void main(String[] args) {
        int n = 5;
        int result = factorial(n);
        System.out.println("Factorial = " + result);
    }
}