// DSA02019 - ĐƯỜNG ĐI DÀI NHẤT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02019%20-%20%C4%90%C6%AF%E1%BB%9CNG%20%C4%90I%20D%C3%80I%20NH%E1%BA%A4T.cpp
import java.io.*;
import java.util.*;

public class DSA02019_DUONG_DI_DAI_NHAT {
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
        int n = in.nextInt(), m = in.nextInt();
        edges = new int[m][2];
        used = new boolean[m];
        best = 0;
        for (int i = 0; i < m; i++) {
            edges[i][0] = in.nextInt();
            edges[i][1] = in.nextInt();
        }
        for (int i = 0; i < n; i++) search(i, 0);
        out.print(best);
    }

    static int[][] edges;
    static boolean[] used;
    static int best;

    static void search(int u, int length) {
        best = Math.max(best, length);
        for (int i = 0; i < edges.length; i++)
            if (!used[i]) {
                int v = edges[i][0] == u ? edges[i][1] : edges[i][1] == u ? edges[i][0] : -1;
                if (v < 0) continue;
                used[i] = true;
                search(v, length + 1);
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
