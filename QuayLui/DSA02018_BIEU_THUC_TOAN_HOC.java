// DSA02018 - BIỂU THỨC TOÁN HỌC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02018%20-%20BI%E1%BB%82U%20TH%E1%BB%A8C%20TO%C3%81N%20H%E1%BB%8CC.cpp
import java.io.*;
import java.util.*;

public class DSA02018_BIEU_THUC_TOAN_HOC {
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
        for (int i = 0; i < 5; i++) a[i] = in.nextInt();
        out.print(search(0, 0) ? "YES" : "NO");
    }

    static int[] a = new int[5];

    static boolean search(int mask, long value) {
        if (mask == 31) return value == 23;
        for (int i = 0; i < 5; i++)
            if ((mask & (1 << i)) == 0) {
                int next = mask | (1 << i);
                if (mask == 0) {
                    if (search(next, a[i])) return true;
                } else if (search(next, value + a[i])
                        || search(next, value - a[i])
                        || search(next, value * a[i])) return true;
            }
        return false;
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
