import java.util.Scanner;
public class capitalize{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        String str[]=new String[n];
        for (int i =0; i < n; i++){
        str[i]=sc.nextLine();
        }
         for (int i = 0; i < n; i++) {
             String a=str[i];
             a=a.toLowerCase();
             a=a.substring(0,1).toUpperCase()+a.substring(1);
             System.out.println(a+" ");
         }   
        }
    }
