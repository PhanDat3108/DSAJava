// CTDL_002 - Tổng dãy con = K
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/CTDL_002%20-%20T%E1%BB%95ng%20d%C3%A3y%20con%20%3D%20K.cpp
import java.io.*;
import java.util.*;

public class CTDL_002_TONG_DAY_CON_K {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        int n = in.nextInt();
        target = in.nextLong();
        a = new int[n];
        count = 0;
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        search(0, 0, new ArrayList<>());
        out.println(count);
    }

    static int[] a;
    static long target, count;

    static void search(int p, long sum, List<Integer> path) {
        if (p == a.length) {
            if (sum == target) {
                count++;
                for (int v : path) out.print(v + " ");
                out.println();
            }
            return;
        }
        search(p + 1, sum, path);
        path.add(a[p]);
        search(p + 1, sum + a[p], path);
        path.remove(path.size() - 1);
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
