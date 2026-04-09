import java.util.Scanner;
public class Main5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int weight = 0; weight < n; weight++) {
            arr[weight] = sc.nextInt();
        }
        int []value=new int[n];
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        int capacity=sc.nextInt();
        System.out.println(capacity);

    }
}
