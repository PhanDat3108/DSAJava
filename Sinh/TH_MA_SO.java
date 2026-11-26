// TH_MaSo - MÃ SỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/M%C3%83%20S%E1%BB%90.cpp
import java.io.*;
import java.util.*;

public class TH_MA_SO {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        int n = in.nextInt();
        words(new char[n], new boolean[n], 0);
    }

    static void words(char[] a, boolean[] used, int p) {
        if (p == a.length) {
            numbers(new String(a), new char[a.length], 0);
            return;
        }
        for (int i = 0; i < a.length; i++)
            if (!used[i]) {
                used[i] = true;
                a[p] = (char) ('A' + i);
                words(a, used, p + 1);
                used[i] = false;
            }
    }

    static void numbers(String word, char[] a, int p) {
        if (p == a.length) {
            out.println(word + new String(a));
            return;
        }
        for (int i = 1; i <= a.length; i++) {
            a[p] = (char) ('0' + i);
            numbers(word, a, p + 1);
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
