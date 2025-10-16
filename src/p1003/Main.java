package p1003;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 讀取3字串數量
        int n = scanner.nextInt();
        scanner.nextLine(); // 吃掉換行符

        StringBuilder sb = new StringBuilder();
        // 讀取字串並拼接
        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            sb.append(line);
        }
        String S = sb.toString();

        // 讀取查詢數
        int m = scanner.nextInt();
        scanner.nextLine();

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < m; i++) {
            int a = scanner.nextInt();
            // 取出第a個字元(1-based)，Java字串索引是0-based
            result.append(S.charAt(a - 1));
        }

        // 輸出結果
        System.out.println(result.toString());

        scanner.close();
    }
}