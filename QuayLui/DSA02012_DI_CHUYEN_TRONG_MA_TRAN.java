// DSA02012 - DI CHUYỂN TRONG MA TRẬN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02012%20-%20DI%20CHUY%E1%BB%82N%20TRONG%20MA%20TR%E1%BA%ACN.cpp
import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class DSA02012_DI_CHUYEN_TRONG_MA_TRAN {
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
        for (int i = 0; i < n * m; i++) in.nextInt();
        memo = new BigInteger[n + 1][m + 1];
        out.print(paths(n, m));
    }

    static BigInteger[][] memo;

    static BigInteger paths(int n, int m) {
        if (n <= 0 || m <= 0) return BigInteger.ZERO;
        if (n == 1 || m == 1) return BigInteger.ONE;
        if (memo[n][m] == null) memo[n][m] = paths(n - 1, m).add(paths(n, m - 1));
        return memo[n][m];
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
