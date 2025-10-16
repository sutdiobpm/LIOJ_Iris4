package p1002;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            if (a == 0 && b == 0) {
                break; // 結束條件
            }
            System.out.println(Math.max(a, b));
        }
        sc.close();
    }
}

