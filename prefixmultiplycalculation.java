import java.util.Scanner;
public class prefixmultiplycalculation{
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] prefixproduct = new int[n];
        prefixproduct[0] = arr[0];  
        for (int i = 1; i < n; i++) {
            prefixproduct[i] = prefixproduct[i - 1] * arr[i];
        }
        System.out.println("Prefix Product Array:");
        for (int i = 0; i < n; i++) {
            System.out.print(prefixproduct[i] + " ");
        }           
    sc.close(); 
}
}