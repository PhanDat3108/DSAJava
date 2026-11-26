// DSA02014 - TỪ ĐIỂN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02014%20-%20T%E1%BB%AA%20%C4%90I%E1%BB%82N.cpp
// Giữ thứ tự duyệt của nguồn; cắt nhánh không phải tiền tố từ điển.

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class DSA02014_TU_DIEN {
    public static int N, m;
    public static String[][] arr;
    public static boolean[][] used;
    public static Set<String> words = new HashSet<>(), prefixes = new HashSet<>();
    public static List<String> results = new ArrayList<>();

    public static void xuLy(Scanner sc) {
        int K = sc.nextInt();
        N = sc.nextInt();
        m = sc.nextInt();
        words.clear();
        prefixes.clear();
        results.clear();
        for (int i = 0; i < K; i++) {
            String word = sc.next();
            words.add(word);
            for (int j = 1; j <= word.length(); j++) {
                prefixes.add(word.substring(0, j));
            }
        }
        arr = new String[N][m];
        used = new boolean[N][m];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < m; j++) {
                arr[i][j] = sc.next();
            }
        }
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < m; j++) {
                backtrack(i, j, "");
            }
        }
        if (results.isEmpty()) {
            System.out.print(-1);
        } else {
            for (String s : results) {
                System.out.print(s + " ");
            }
        }
    }

    public static void backtrack(int r, int c, String prefix) {
        String s = prefix + arr[r][c];
        if (!prefixes.contains(s)) {
            return;
        }
        if (words.contains(s)) {
            results.add(s);
        }
        used[r][c] = true;
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                int x = r + dr, y = c + dc;
                if (x >= 0 && x < N && y >= 0 && y < m && !used[x][y]) {
                    backtrack(x, y, s);
                }
            }
        }
        used[r][c] = false;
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
