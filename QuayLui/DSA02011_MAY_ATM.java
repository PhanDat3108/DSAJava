// DSA02011 - MÁY ATM
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02011%20-%20M%C3%81Y%20ATM.cpp
import java.io.*;
import java.util.*;

public class DSA02011_MAY_ATM {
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
        best = n + 1;
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        Arrays.sort(a);
        suffix = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) suffix[i] = suffix[i + 1] + a[n - 1 - i];
        search(0, 0, 0);
        out.print(best > n ? -1 : best);
    }

    static int[] a;
    static long[] suffix;
    static long target;
    static int best;

    static void search(int p, long sum, int count) {
        if (sum == target) {
            best = Math.min(best, count);
            return;
        }
        if (p == a.length || sum > target || count >= best || sum + suffix[p] < target) return;
        search(p + 1, sum + a[a.length - 1 - p], count + 1);
        search(p + 1, sum, count);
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
