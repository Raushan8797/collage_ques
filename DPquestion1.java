package collage;

import java.util.Scanner;

public class DPquestion1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        boolean[] blocked = new boolean[n + 1];
        for (int i = 0; i < m; i++) {
            int floor = sc.nextInt();
            blocked[floor] = true;
        }

        int[] DP = new int[n + 1];
        DP[0] = 1;
        for (int i = 1; i <= n; i++) {
            if (blocked[i]) {
                DP[i] = 0;
            } else {
                int oneStep = DP[i - 1];
                int twoStep = (i>=2) ? DP[i-2] : 0;
                DP[i] = oneStep + twoStep;
            }
        }
        System.out.println(DP[n]);
    }
}