// DI CHUYỂN TRONG MÊ CUNG
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/DI%20CHUY%E1%BB%82N%20TRONG%20M%C3%8A%20CUNG.cpp
import java.io.*;
import java.util.*;

public class TH_DI_CHUYEN_TRONG_ME_CUNG {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        int cases = in.nextInt();
        while (cases-- > 0) {
            solve();
            out.println();
        }
        out.flush();
    }

    static void solve() throws Exception {
        n = in.nextInt();
        grid = new int[n][n];
        results.clear();
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) grid[i][j] = in.nextInt();
        if (grid[0][0] == 1 && grid[n - 1][n - 1] == 1) walk(0, 0, "");
        if (results.isEmpty()) out.print(-1);
        else {
            out.print(results.size() + " ");
            for (String s : results) out.print(s + " ");
        }
    }

    static int n;
    static int[][] grid;
    static List<String> results = new ArrayList<>();
    static final int[] DR = {1, 0, 0, -1}, DC = {0, -1, 1, 0};
    static final String MOVES = "DLRU";

    static void walk(int r, int c, String path) {
        if (r == n - 1 && c == n - 1) {
            results.add(path);
            return;
        }
        grid[r][c] = 0;
        for (int d = 0; d < DR.length; d++) {
            int x = r + DR[d], y = c + DC[d];
            if (x >= 0 && x < n && y >= 0 && y < n && grid[x][y] == 1)
                walk(x, y, path + MOVES.charAt(d));
        }
        grid[r][c] = 1;
    }

    // Đọc token hoặc dòng; không cần thư viện bên ngoài.
    static final class FastScanner {
        private final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        private StringTokenizer tokens;

        String next() throws IOException {
            while (tokens == null || !tokens.hasMoreTokens()) {
                String line = reader.readLine();
                if (line == null) return null;
                tokens = new StringTokenizer(line);
            }
            return tokens.nextToken();
        }

        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }

        long nextLong() throws IOException {
            return Long.parseLong(next());
        }

        String nextLine() throws IOException {
            if (tokens != null && tokens.hasMoreTokens()) {
                StringBuilder line = new StringBuilder(tokens.nextToken());
                while (tokens.hasMoreTokens()) line.append(' ').append(tokens.nextToken());
                return line.toString();
            }
            tokens = null;
            return reader.readLine();
        }
    }
}
