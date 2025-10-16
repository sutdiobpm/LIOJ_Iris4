package p1006;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt(); // 座位數 (偶數, 2 <= N <= 30)
        int M = sc.nextInt(); // 被佔走的座位數

        boolean[] occupied = new boolean[N + 1]; // 1-based
        for (int i = 0; i < M; i++) {
            int seat = sc.nextInt();
            occupied[seat] = true;
        }

        List<int[]> pairs = new ArrayList<>();

        // 橫向相鄰 (1,2), (3,4), ...
        for (int i = 1; i <= N; i += 2) {
            pairs.add(new int[]{i, i + 1});
        }

        // 直向相鄰 (1,3), (3,5), ... (奇數串)
        for (int i = 1; i <= N - 2; i += 2) {
            pairs.add(new int[]{i, i + 2});
        }

        // 直向相鄰 (2,4), (4,6), ... (偶數串)
        for (int i = 2; i <= N - 2; i += 2) {
            pairs.add(new int[]{i, i + 2});
        }

        int count = 0;
        for (int[] p : pairs) {
            int a = p[0], b = p[1];
            if (!occupied[a] && !occupied[b]) {
                count++;
            }
        }

        System.out.println(count);
    }
}

