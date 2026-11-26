// NGƯỜI DU LỊCH
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/NG%C6%AF%E1%BB%9CI%20DU%20L%E1%BB%8ACH.cpp
import java.io.*;
import java.util.*;

public class TH_NGUOI_DU_LICH {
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
            out.println("(1,1)");
            out.print(a[0][0]);
            return;
        }
        path = new int[n];
        bestPath = new int[n];
        best = Long.MAX_VALUE;
        boolean[] used = new boolean[n];
        used[0] = true;
        search(0, 1, 0, used);
        out.print("(");
        for (int v : bestPath) out.print((v + 1) + ",");
        out.println("1)");
        out.print(best);
    }

    static int[] path, bestPath;
    static int n;
    static long[][] a;
    static long minEdge, best;

    static void search(int last, int count, long sum, boolean[] used) {
        if (count == n) {
            if (sum + a[last][0] < best) {
                best = sum + a[last][0];
                bestPath = path.clone();
            }
            return;
        }
        if (sum + minEdge * (n - count + 1) >= best) return;
        for (int i = 1; i < n; i++)
            if (!used[i]) {
                path[count] = i;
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
