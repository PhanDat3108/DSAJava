// DSA01008 - XÂU NHỊ PHÂN CÓ K BIT 1
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01008%20-%20X%C3%82U%20NH%E1%BB%8A%20PH%C3%82N%20C%C3%93%20K%20BIT%201.cpp
import java.io.*;
import java.util.*;

public class DSA01008_XAU_NHI_PHAN_CO_K_BIT_1 {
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
        generate(new char[n], 0, k);
    }

    static void generate(char[] a, int p, int left) {
        if (left < 0 || left > a.length - p) return;
        if (p == a.length) {
            out.println(new String(a));
            return;
        }
        a[p] = '0';
        generate(a, p + 1, left);
        a[p] = '1';
        generate(a, p + 1, left - 1);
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
