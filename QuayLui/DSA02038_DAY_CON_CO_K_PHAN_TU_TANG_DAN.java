// DSA02038 - DÃY CON CÓ K PHẦN TỬ TĂNG DẦN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02038%20-%20D%C3%83Y%20CON%20C%C3%93%20K%20PH%E1%BA%A6N%20T%E1%BB%AC%20T%C4%82NG%20D%E1%BA%A6N.cpp
import java.io.*;
import java.util.*;

public class DSA02038_DAY_CON_CO_K_PHAN_TU_TANG_DAN {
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
        int n = in.nextInt(), k = in.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        Arrays.sort(a);
        choose(a, new int[k], 0, 0);
    }

    static void choose(int[] a, int[] path, int p, int start) {
        if (p == path.length) {
            for (int v : path) out.print(v + " ");
            out.println();
            return;
        }
        for (int i = start; i <= a.length - (path.length - p); i++) {
            path[p] = a[i];
            choose(a, path, p + 1, i + 1);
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
