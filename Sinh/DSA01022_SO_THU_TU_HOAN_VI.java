// DSA01022 - SỐ THỨ TỰ HOÁN VỊ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01022%20-%20S%E1%BB%90%20TH%E1%BB%A8%20T%E1%BB%B0%20HO%C3%81N%20V%E1%BB%8A.cpp
// Tính hạng trực tiếp để tránh lỗi dừng sinh của bản C++.
import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class DSA01022_SO_THU_TU_HOAN_VI {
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
        BigInteger[] factorial = new BigInteger[n + 1];
        factorial[0] = BigInteger.ONE;
        for (int i = 1; i <= n; i++)
            factorial[i] = factorial[i - 1].multiply(BigInteger.valueOf(i));
        boolean[] used = new boolean[n + 1];
        BigInteger rank = BigInteger.ONE;
        for (int i = 0; i < n; i++) {
            int v = in.nextInt(), less = 0;
            for (int j = 1; j < v; j++) if (!used[j]) less++;
            rank = rank.add(factorial[n - i - 1].multiply(BigInteger.valueOf(less)));
            used[v] = true;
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
