import java.util.*;
public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            char[] arr = new char[n];
            int sum = 0;
            for (int i = 0; i < n; i++) {
                arr[i] = sc.next().charAt(0);
            }
            for (int i = 0; i < n; i++) {
                sum += arr[i] - 'a' + 1;
            }
            System.out.print(sum);
        }
    }
}
