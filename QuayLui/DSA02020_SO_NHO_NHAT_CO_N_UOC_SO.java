// DSA02020 - SỐ NHỎ NHẤT CÓ N ƯỚC SỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02020%20-%20S%E1%BB%90%20NH%E1%BB%8E%20NH%E1%BA%A4T%20C%C3%93%20N%20%C6%AF%E1%BB%9AC%20S%E1%BB%90.cpp
// Quay lui các số mũ không tăng; BigInteger tránh tràn số khi nhân.
import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class DSA02020_SO_NHO_NHAT_CO_N_UOC_SO {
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
        best = BigInteger.ONE.shiftLeft(n - 1);
        search(0, n - 1, n, BigInteger.ONE);
        out.print(best);
    }

    static final int[] PRIMES = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47};
    static BigInteger best;

    static void search(int p, int maxExponent, int remaining, BigInteger value) {
        if (remaining == 1) {
            if (value.compareTo(best) < 0) best = value;
            return;
        }
        if (p == PRIMES.length) return;
        BigInteger power = value;
        for (int exponent = 1; exponent <= maxExponent && exponent < remaining; exponent++) {
            power = power.multiply(BigInteger.valueOf(PRIMES[p]));
            if (power.compareTo(best) >= 0) break;
            if (remaining % (exponent + 1) == 0)
                search(p + 1, exponent, remaining / (exponent + 1), power);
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
