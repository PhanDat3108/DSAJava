// DI CHUYỂN TRONG MÊ CUNG
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/DI%20CHUY%E1%BB%82N%20TRONG%20M%C3%8A%20CUNG.cpp

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TH_DI_CHUYEN_TRONG_ME_CUNG {
    public static int N;
    public static int[][] grid;
    public static List<String> results = new ArrayList<>();
    public static final String MOVES = "DLRU";

    public static void xuLy(Scanner sc) {
        N = sc.nextInt();
        grid = new int[N][N];
        results.clear();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        if (grid[0][0] == 1 && grid[N - 1][N - 1] == 1) {
            backtrack(0, 0, "");
        }
        if (results.isEmpty()) {
            System.out.print(-1);
        } else {
            System.out.print(results.size() + " ");
            for (String s : results) {
                System.out.print(s + " ");
            }
        }
    }

    public static final int[] DR = {1, 0, 0, -1}, DC = {0, -1, 1, 0};

    public static void backtrack(int r, int c, String path) {
        if (r == N - 1 && c == N - 1) {
            results.add(path);
            return;
        }
        grid[r][c] = 0;
        for (int d = 0; d < DR.length; d++) {
            int x = r + DR[d], y = c + DC[d];
            if (x >= 0 && x < N && y >= 0 && y < N && grid[x][y] == 1) {
                backtrack(x, y, path + MOVES.charAt(d));
            }
        }
        grid[r][c] = 1;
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
