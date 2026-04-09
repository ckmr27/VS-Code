import java.util.Scanner;

public class removeDuplicates {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
    }
    int k=removeDuplicates(arr);
    System.out.println("Array without duplicates:");
    for(int i=0;i<k;i++){
        System.out.print(arr[i]+" ");
    }
    }

    public static int removeDuplicates(int[] arr) {
        if (arr.length == 0) return 0;
        int k = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[k]) {
                k++;
                arr[k] = arr[i];
            }
        }
        return k + 1;
    }
}
