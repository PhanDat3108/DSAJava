// DSA02036 - DÃY CON CÓ TỔNG LẺ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02036%20-%20D%C3%83Y%20CON%20C%C3%93%20T%E1%BB%94NG%20L%E1%BA%BA.cpp
import java.io.*;
import java.util.*;

public class DSA02036_DAY_CON_CO_TONG_LE {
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
        int n = in.nextInt();
        a = new int[n];
        results.clear();
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        Arrays.sort(a);
        for (int l = 0, r = n - 1; l < r; l++, r--) {
            int t = a[l];
            a[l] = a[r];
            a[r] = t;
        }
        search(0, 0, new ArrayList<>());
        results.sort(
                (x, y) -> {
                    for (int i = 0; i < Math.min(x.size(), y.size()); i++) {
                        int c = Integer.compare(x.get(i), y.get(i));
                        if (c != 0) return c;
                    }
                    return Integer.compare(x.size(), y.size());
                });
        List<Integer> previous = null;
        for (List<Integer> row : results) {
            if (row.equals(previous)) continue;
            for (int v : row) out.print(v + " ");
            out.println();
            previous = row;
        }
    }

    static int[] a;
    static List<List<Integer>> results = new ArrayList<>();

    static boolean prime(long value) {
        if (value < 2) return false;
        for (long d = 2; d <= value / d; d++) if (value % d == 0) return false;
        return true;
    }

    static void search(int start, long sum, List<Integer> path) {
        if (!path.isEmpty() && sum % 2 != 0) results.add(new ArrayList<>(path));
        for (int i = start; i < a.length; i++) {
            path.add(a[i]);
            search(i + 1, sum + a[i], path);
            path.remove(path.size() - 1);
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
