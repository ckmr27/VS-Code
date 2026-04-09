import java.util.Scanner;
public class FakeCoinProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of coins: ");
        int n = sc.nextInt();
        int [] coins = new int[n];
        System.out.println("Enter coins weights:");
        for (int i = 0; i < n; i++) {
            coins[i] = sc.nextInt();
        }
        int fakeindex=-1;
        int min=coins[0];
        for (int i = 1; i < n; i++) {
            if(coins[i]<min){
                min=coins[i];
                fakeindex=i;
            }    
    }
    System.out.println("Fake coin found at position: "+fakeindex);
    System.out.println("Fake coin weight: "+min);
    }
}
