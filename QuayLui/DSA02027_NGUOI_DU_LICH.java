// DSA02027 - NGƯỜI DU LỊCH
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02027%20-%20NG%C6%AF%E1%BB%9CI%20DU%20L%E1%BB%8ACH.cpp
import java.io.*;
import java.util.*;

public class DSA02027_NGUOI_DU_LICH {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        n = in.nextInt();
        a = new long[n][n];
        minEdge = Long.MAX_VALUE;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                a[i][j] = in.nextLong();
                if (i != j) minEdge = Math.min(minEdge, a[i][j]);
            }
        if (n == 1) {
            out.print(a[0][0]);
            return;
        }
        best = Long.MAX_VALUE;
        boolean[] used = new boolean[n];
        used[0] = true;
        search(0, 1, 0, used);
        out.print(best);
    }

    static int n;
    static long[][] a;
    static long minEdge, best;

    static void search(int last, int count, long sum, boolean[] used) {
        if (count == n) {
            best = Math.min(best, sum + a[last][0]);
            return;
        }
        if (sum + minEdge * (n - count + 1) >= best) return;
        for (int i = 1; i < n; i++)
            if (!used[i]) {
                used[i] = true;
                search(i, count + 1, sum + a[last][i], used);
                used[i] = false;
            }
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
