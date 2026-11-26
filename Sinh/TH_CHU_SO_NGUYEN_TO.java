// TH_ChuSoNguyenTo - CHỮ SỐ NGUYÊN TỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/CH%E1%BB%AE%20S%E1%BB%90%20NGUY%C3%8AN%20T%E1%BB%90.cpp
import java.io.*;
import java.util.*;

public class TH_CHU_SO_NGUYEN_TO {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        int n = in.nextInt();
        for (int length = 4; length <= n; length++) generate(new char[length], 0, 0);
    }

    static final char[] DIGITS = {'2', '3', '5', '7'};

    static void generate(char[] a, int p, int mask) {
        if (Integer.bitCount(mask) + a.length - p < 4) return;
        if (p == a.length) {
            if (mask == 15 && a[p - 1] != '2') out.println(new String(a));
            return;
        }
        for (int i = 0; i < 4; i++) {
            a[p] = DIGITS[i];
            generate(a, p + 1, mask | (1 << i));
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
