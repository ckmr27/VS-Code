import java.util.Scanner;

public class FractionalKnapsack {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        int[] weight = new int[n];
        int[] value = new int[n];
        double[] ratio = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter weight and value of item " + i + ": ");
            weight[i] = sc.nextInt();
            value[i] = sc.nextInt();
            ratio[i] = (double) value[i] / weight[i];
        }
        System.out.print("Enter knapsack capacity: ");
        int W = sc.nextInt();
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (ratio[i] < ratio[j]) {
                    double temp = ratio[i];
                    ratio[i] = ratio[j];
                    ratio[j] = temp;
                    int tw = weight[i];
                    weight[i] = weight[j];
                    weight[j] = tw;
                    int tv = value[i];
                    value[i] = value[j];
                    value[j] = tv;
                }
            }
        }
        double totalValue = 0;
        int currentWeight = 0;
        System.out.println("\nSelected items:");
        for (int i = 0; i < n; i++) {
            if (currentWeight + weight[i] <= W) {
                currentWeight += weight[i];
                totalValue += value[i];
                System.out.println("Item " + i + " fully taken");
            } else {
                int remaining = W - currentWeight;
                double fraction = (double) remaining / weight[i];
                totalValue += value[i] * fraction;
                System.out.println("Item " + i + " fraction taken");
                break;
            }
        }
        System.out.println("\nMaximum value = " + totalValue);
        sc.close();
    }
} 
