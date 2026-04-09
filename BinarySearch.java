import java.util.Scanner;
public class BinarySearch {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number of elements:");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter Sorted elements:");
        for(int i=0; i<n; i++){
            arr[i] = scanner.nextInt();
        }
        System.out.println("Enter element to search:");
        int key = scanner.nextInt();
       int low=0, high=n-1;
       int index = -1;
       while(low <= high){  
              int mid = low + (high - low) / 2;
              if(arr[mid] == key){
                index = mid;
                break;
              }
              else if(arr[mid] < key){
                low = mid + 1;
              }
              else{
                high = mid - 1;
              }
         }if(index != -1){
            System.out.println("Element " + arr[index] + " found at index: " + index);
         }
         else{
            System.out.println("Element not found");
    }
}
}
