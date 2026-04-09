import java.util.Scanner;
public class Main4 {
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        String a=sc.nextLine();
        String str[]=a.split(" ");
        int index;
        index= str.length-1;
        System.out.println(str[index].length());
    }
}
