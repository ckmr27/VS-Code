import java.util.Scanner;
public class main6 {
    public static void main(String []args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter first large number:");
        String num1 = sc.next();
        System.out.println("Enter second large number:");
        String num2 = sc.next();
        int m = num1.length();
        int n = num2.length();
        int result[]=new int[m+n];
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>=0;j--){
                int mul = (num1.charAt(i)-'0')*(num2.charAt(j)-'0');
                int sum = mul + result[i+j+1];
                result[i+j+1] = sum%10;
                result[i+j] += sum/10; 
            }
        }System.out.println("result: ");
        for(int num:result){
            if(!(num==0 && result[0]==num))
                System.out.print(num);
        }
    }
}
