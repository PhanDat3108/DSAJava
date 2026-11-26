// DSA02025 - KÝ TỰ LẶP
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02025%20-%20K%C3%9D%20T%E1%BB%B0%20L%E1%BA%B6P.cpp

import java.util.Scanner;

public class DSA02025_KY_TU_LAP {
    public static int N, best;
    public static int[][] cost;

    public static void xuLy(Scanner sc) {
        N = sc.nextInt();
        String[] words = new String[N];
        int[] masks = new int[N];
        for (int i = 0; i < N; i++) {
            words[i] = sc.next();
            for (char c : words[i].toCharArray()) {
                masks[i] |= 1 << (c - 'A');
            }
        }
        cost = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                cost[i][j] = Integer.bitCount(masks[i] & masks[j]);
            }
        }
        best = Integer.MAX_VALUE;
        backtrack(0, -1, 0, new boolean[N]);
        System.out.print(best);
    }

    public static void backtrack(int count, int previous, int sum, boolean[] used) {
        if (sum >= best) {
            return;
        }
        if (count == N) {
            best = sum;
            return;
        }
        for (int i = 0; i < N; i++) {
            if (!used[i]) {
                used[i] = true;
                backtrack(count + 1, i, sum + (previous < 0 ? 0 : cost[previous][i]), used);
                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
