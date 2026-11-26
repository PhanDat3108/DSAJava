// DSA01023 - SỐ THỨ TỰ TỔ HỢP
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01023%20-%20S%E1%BB%90%20TH%E1%BB%A8%20T%E1%BB%B0%20T%E1%BB%94%20H%E1%BB%A2P.cpp
import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class DSA01023_SO_THU_TU_TO_HOP {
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
        int n = in.nextInt(), k = in.nextInt(), previous = 0;
        BigInteger[][] c = new BigInteger[n + 1][n + 1];
        for (int i = 0; i <= n; i++) {
            Arrays.fill(c[i], BigInteger.ZERO);
            c[i][0] = BigInteger.ONE;
            for (int j = 1; j <= i; j++) c[i][j] = c[i - 1][j - 1].add(c[i - 1][j]);
        }
        BigInteger rank = BigInteger.ONE;
        for (int i = 0; i < k; i++) {
            int v = in.nextInt();
            for (int j = previous + 1; j < v; j++) rank = rank.add(c[n - j][k - i - 1]);
            previous = v;
        }
        out.print(rank);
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
