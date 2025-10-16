package p1005;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    // 計算 n 的「真因數和」（不含 n 本身）
    private static long sumProperDivisors(int n) {
        if (n <= 1) return 0;       // 定義上 1 的真因數和為 0
        long sum = 1;               // 任何 n>1 都至少包含 1
        int sqrt = (int) Math.sqrt(n);
        for (int i = 2; i <= sqrt; i++) {
            if (n % i == 0) {
                int j = n / i;
                sum += i;
                if (j != i) sum += j; // 避免平方根重複加
            }
        }
        return sum;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;     // 跳過空行
            int n;
            try {
                n = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                // 若同一行有多個數字（以空白分隔），逐一處理
                String[] parts = line.split("\\s+");
                for (String p : parts) {
                    if (p.isEmpty()) continue;
                    int x = Integer.parseInt(p);
                    if (x == 0) return;
                    process(x);
                }
                continue;
            }
            if (n == 0) break;
            process(n);
        }
    }

    private static void process(int n) throws IOException {
        long a = n;
        long b = sumProperDivisors(n);
        if (b != a && b > 0) {
            long back = (b <= Integer.MAX_VALUE) ? sumProperDivisors((int) b)
                    : -1; // 極大值保護，但本題範圍足夠
            if (back == a) {
                System.out.println(b);
                return;
            }
        }
        System.out.println("QQ");
    }
}
