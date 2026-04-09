import java.util.*;
public class interpolation_search {
 static int search(int arr[],int  key){
    int low=0;
    int high=arr.length-1;
    while(low<=high && key>=arr[low] && key<=arr[high]){
        int pos=low+((key-arr[low])*(high-low))/(arr[high]-arr[low]);
        if(arr[pos]==key)
            return pos;
        if(arr[pos]<key)
             low=pos+1;
        else
            high=pos-1;
    }
    return -1;
 }   
 public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the number of elements :");
    int n= sc.nextInt();
    int arr[]=new int[n];
    System.out.println("Enter sorted elements:");
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    System.out.println("Enter element to search:");
    int key=sc.nextInt();
    int result=search(arr,key);
    if(result==-1)
        System.out.println("Element not Found");
    else
        System.out.println("Element found at index: " + result);
 }
}
//Time Complexity: O(log log n) in the best case, O(n) in the worst case
//Space Complexity: O(1)
//what is interpolation search?
/*Interpolation Search:
Interpolation Search is a searching algorithm used to find an element in a sorted array.
It improves binary search by estimating the position of the target value based on the value distribution.

In Interpolation Search, we predict where the element might be located using a formula.

Formula Used

pos = low + \frac{(key - arr[low])}{(arr[high] - arr[low])} \times (high - low)

Where:

low → starting index

high → last index

key → element to search

pos → estimated position

Algorithm (Step-by-Step)

1)Start with low = 0 and high = n − 1.
2)Check if the key lies between arr[low] and arr[high].
3)Calculate the estimated position (pos) using the formula.
4)If arr[pos] == key → element found.
5)If arr[pos] < key → move low = pos + 1.
6)If arr[pos] > key → move high = pos − 1.
7)Repeat until the element is found or the search range becomes invalid.
 */

