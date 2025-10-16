package p1004;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int M = scanner.nextInt();
        for (int i = 0; i < M; i++) {
            String A = scanner.next();
            String B = scanner.next();
            int K = scanner.nextInt();

            int comparison = compareStringNumber(A, B);
            boolean A_wins;

            if (K == 1) {
                // 比較A是否比B大
                A_wins = (comparison > 0);
            } else {
                // 比較A是否比B小
                A_wins = (comparison < 0);
            }

            if (comparison == 0) {
                System.out.println("DRAW");
            } else if (A_wins) {
                System.out.println("A");
            } else {
                System.out.println("B");
            }
        }
        scanner.close();
    }

    // 比較兩個數字的字串大小，返回值：
    // >0 表示A > B
    // 0 表示相等
    // <0 表示A < B
    private static int compareStringNumber(String A, String B) {
        // 先比較長度
        if (A.length() > B.length()) {
            return 1;
        } else if (A.length() < B.length()) {
            return -1;
        } else {
            // 長度相等，用字典序比較
            return A.compareTo(B);
        }
    }
}
