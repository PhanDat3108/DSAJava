// DSA02030 - LIỆT KÊ XÂU KÝ TỰ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02030%20-%20LI%E1%BB%86T%20K%C3%8A%20X%C3%82U%20K%C3%9D%20T%E1%BB%B0.cpp
import java.io.*;
import java.util.*;

public class DSA02030_LIET_KE_XAU_KY_TU {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        char end = in.next().charAt(0);
        int k = in.nextInt();
        generate(new char[k], 0, 'A', end);
    }

    static void generate(char[] a, int p, char first, char last) {
        if (p == a.length) {
            out.println(new String(a));
            return;
        }
        for (char c = first; c <= last; c++) {
            a[p] = c;
            generate(a, p + 1, c, last);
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
