// DSA02019 - ĐƯỜNG ĐI DÀI NHẤT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02019%20-%20%C4%90%C6%AF%E1%BB%9CNG%20%C4%90I%20D%C3%80I%20NH%E1%BA%A4T.cpp

import java.util.Scanner;

public class DSA02019_DUONG_DI_DAI_NHAT {
    public static int[][] edges;
    public static boolean[] used;
    public static int best;

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), m = sc.nextInt();
        edges = new int[m][2];
        used = new boolean[m];
        best = 0;
        for (int i = 0; i < m; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
        }
        for (int i = 0; i < N; i++) {
            backtrack(i, 0);
        }
        System.out.print(best);
    }

    public static void backtrack(int u, int length) {
        best = Math.max(best, length);
        for (int i = 0; i < edges.length; i++) {
            if (!used[i]) {
                int v = edges[i][0] == u ? edges[i][1] : edges[i][1] == u ? edges[i][0] : -1;
                if (v < 0) {
                    continue;
                }
                used[i] = true;
                backtrack(v, length + 1);
                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T > 0) {
            T--;
            xuLy(sc);
            System.out.println();
        }
    }
}
