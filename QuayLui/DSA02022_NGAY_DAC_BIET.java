// DSA02022 - NGÀY ĐẶC BIỆT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02022%20-%20NG%C3%80Y%20%C4%90%E1%BA%B6C%20BI%E1%BB%86T.cpp
import java.io.*;
import java.util.*;

public class DSA02022_NGAY_DAC_BIET {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        generate(new char[8], 0);
    }

    static void generate(char[] a, int p) {
        if (p == 8) {
            String s = new String(a);
            int d = Integer.parseInt(s.substring(0, 2)), m = Integer.parseInt(s.substring(2, 4));
            if (d > 0 && d <= 31 && m > 0 && m <= 12 && a[4] == '2')
                out.println(s.substring(0, 2) + "/" + s.substring(2, 4) + "/" + s.substring(4));
            return;
        }
        for (char c : new char[] {'0', '2'}) {
            a[p] = c;
            generate(a, p + 1);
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
