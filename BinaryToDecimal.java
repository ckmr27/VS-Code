import java.util.Scanner;
public class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[4];
        for (int i = 0; i < 4; i++) {
            arr[i] = sc.nextInt();
        }
        int decimal = 0;
        int power = 1;
        for (int i = 4 - 1; i >= 0; i--) {
            decimal = decimal + arr[i] * power;
            power = power * 2;
        }
        System.out.println(decimal);
    }
}
/*alternate method
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int arr[]=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
        int result=0;
        for(int a:arr){
        result=result*2+a;
        }
        System.out.println(result);
}
}
*/