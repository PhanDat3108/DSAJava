// DSA02028 - CHIA ĐỀU
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02028%20-%20CHIA%20%C4%90%E1%BB%80U.cpp
import java.io.*;
import java.util.*;

public class DSA02028_CHIA_DEU {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        n = in.nextInt();
        int k = in.nextInt();
        prefix = new long[n + 1];
        for (int i = 1; i <= n; i++) prefix[i] = prefix[i - 1] + in.nextLong();
        if (k <= 0 || k > n || prefix[n] % k != 0) {
            out.print(0);
            return;
        }
        target = prefix[n] / k;
        out.print(search(0, k));
    }

    static int n;
    static long[] prefix;
    static long target;

    static long search(int start, int groups) {
        if (groups == 1) return start < n && prefix[n] - prefix[start] == target ? 1 : 0;
        long count = 0;
        for (int end = start + 1; end <= n - groups + 1; end++)
            if (prefix[end] - prefix[start] == target) count += search(end, groups - 1);
        return count;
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
