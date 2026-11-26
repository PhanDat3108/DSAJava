// NGƯỜI DU LỊCH
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/NG%C6%AF%E1%BB%9CI%20DU%20L%E1%BB%8ACH.cpp

import java.util.Scanner;

public class TH_NGUOI_DU_LICH {
    public static int[] path, bestPath;
    public static int N;
    public static long[][] arr;
    public static long minEdge, best;

    public static void xuLy(Scanner sc) {
        N = sc.nextInt();
        arr = new long[N][N];
        minEdge = Long.MAX_VALUE;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                arr[i][j] = sc.nextLong();
                if (i != j) {
                    minEdge = Math.min(minEdge, arr[i][j]);
                }
            }
        }
        if (N == 1) {
            System.out.println("(1,1)");
            System.out.print(arr[0][0]);
            return;
        }
        path = new int[N];
        bestPath = new int[N];
        best = Long.MAX_VALUE;
        boolean[] used = new boolean[N];
        used[0] = true;
        backtrack(0, 1, 0, used);
        System.out.print("(");
        for (int v : bestPath) {
            System.out.print((v + 1) + ",");
        }
        System.out.println("1)");
        System.out.print(best);
    }

    public static void backtrack(int last, int count, long sum, boolean[] used) {
        if (count == N) {
            if (sum + arr[last][0] < best) {
                best = sum + arr[last][0];
                bestPath = path.clone();
            }
            return;
        }
        if (sum + minEdge * (N - count + 1) >= best) {
            return;
        }
        for (int i = 1; i < N; i++) {
            if (!used[i]) {
                path[count] = i;
                used[i] = true;
                backtrack(i, count + 1, sum + arr[last][i], used);
                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
