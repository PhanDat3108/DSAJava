// DSA02025 - KÝ TỰ LẶP
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02025%20-%20K%C3%9D%20T%E1%BB%B0%20L%E1%BA%B6P.cpp
import java.io.*;
import java.util.*;

public class DSA02025_KY_TU_LAP {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        n = in.nextInt();
        String[] words = new String[n];
        int[] masks = new int[n];
        for (int i = 0; i < n; i++) {
            words[i] = in.next();
            for (char c : words[i].toCharArray()) masks[i] |= 1 << (c - 'A');
        }
        cost = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) cost[i][j] = Integer.bitCount(masks[i] & masks[j]);
        best = Integer.MAX_VALUE;
        search(0, -1, 0, new boolean[n]);
        out.print(best);
    }

    static int n, best;
    static int[][] cost;

    static void search(int count, int previous, int sum, boolean[] used) {
        if (sum >= best) return;
        if (count == n) {
            best = sum;
            return;
        }
        for (int i = 0; i < n; i++)
            if (!used[i]) {
                used[i] = true;
                search(count + 1, i, sum + (previous < 0 ? 0 : cost[previous][i]), used);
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
