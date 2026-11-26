// DSA02006 - DÃY CON TỔNG BẰNG K
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02006%20-%20D%C3%83Y%20CON%20T%E1%BB%94NG%20B%E1%BA%B0NG%20K.cpp
import java.io.*;
import java.util.*;

public class DSA02006_DAY_CON_TONG_BANG_K {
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
        target = in.nextLong();
        a = new int[n];
        found = false;
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        Arrays.sort(a);
        search(0, 0, new ArrayList<>());
        if (!found) out.print(-1);
    }

    static int[] a;
    static long target;
    static boolean found;

    static void search(int p, long sum, List<Integer> path) {
        if (p == a.length) {
            if (sum == target) {
                found = true;
                StringJoiner s = new StringJoiner(" ", "[", "] ");
                for (int v : path) s.add(Integer.toString(v));
                out.print(s);
            }
            return;
        }
        path.add(a[p]);
        search(p + 1, sum + a[p], path);
        path.remove(path.size() - 1);
        search(p + 1, sum, path);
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
