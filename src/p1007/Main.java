package p1007;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int M = sc.nextInt(); // 有幾組資料
        List<String> names = new ArrayList<>();
        List<Integer> scores = new ArrayList<>();

        int maxScore = -1;

        for (int i = 0; i < M; i++) {
            String name = sc.next();
            int score = sc.nextInt();
            names.add(name);
            scores.add(score);
            if (score > maxScore) {
                maxScore = score;
            }
        }

        for (int i = 0; i < M; i++) {
            if (scores.get(i) == maxScore) {
                System.out.println(names.get(i));
            }
        }
    }
}

