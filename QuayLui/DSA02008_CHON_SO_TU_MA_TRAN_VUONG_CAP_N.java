// DSA02008 - CHỌN SỐ TỪ MA TRẬN VUÔNG CẤP N
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02008%20-%20CH%E1%BB%8CN%20S%E1%BB%90%20T%E1%BB%AA%20MA%20TR%E1%BA%ACN%20VU%C3%94NG%20C%E1%BA%A4P%20N.cpp
import java.io.*;
import java.util.*;

public class DSA02008_CHON_SO_TU_MA_TRAN_VUONG_CAP_N {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        n = in.nextInt();
        target = in.nextLong();
        a = new int[n][n];
        results.clear();
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) a[i][j] = in.nextInt();
        search(0, 0, new boolean[n], new int[n]);
        out.println(results.size());
        for (int[] row : results) {
            for (int v : row) out.print((v + 1) + " ");
            out.println();
        }
    }

    static int n;
    static long target;
    static int[][] a;
    static List<int[]> results = new ArrayList<>();

    static void search(int row, long sum, boolean[] used, int[] path) {
        if (row == n) {
            if (sum == target) results.add(path.clone());
            return;
        }
        for (int col = 0; col < n; col++)
            if (!used[col]) {
                used[col] = true;
                path[row] = col;
                search(row + 1, sum + a[row][col], used, path);
                used[col] = false;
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
