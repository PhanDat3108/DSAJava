// DSA02008 - CHỌN SỐ TỪ MA TRẬN VUÔNG CẤP N
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02008%20-%20CH%E1%BB%8CN%20S%E1%BB%90%20T%E1%BB%AA%20MA%20TR%E1%BA%ACN%20VU%C3%94NG%20C%E1%BA%A4P%20N.cpp

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DSA02008_CHON_SO_TU_MA_TRAN_VUONG_CAP_N {
    public static int N;
    public static long target;
    public static int[][] arr;
    public static List<int[]> results = new ArrayList<>();

    public static void xuLy(Scanner sc) {
        N = sc.nextInt();
        target = sc.nextLong();
        arr = new int[N][N];
        results.clear();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        backtrack(0, 0, new boolean[N], new int[N]);
        System.out.println(results.size());
        for (int[] row : results) {
            for (int v : row) {
                System.out.print((v + 1) + " ");
            }
            System.out.println();
        }
    }

    public static void backtrack(int row, long sum, boolean[] used, int[] path) {
        if (row == N) {
            if (sum == target) {
                results.add(path.clone());
            }
            return;
        }
        for (int col = 0; col < N; col++) {
            if (!used[col]) {
                used[col] = true;
                path[row] = col;
                backtrack(row + 1, sum + arr[row][col], used, path);
                used[col] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
