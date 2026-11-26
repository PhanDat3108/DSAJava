// DSA02031 - GHÉP CHỮ CÁI
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02031%20-%20GH%C3%89P%20CH%E1%BB%AE%20C%C3%81I.cpp
import java.io.*;
import java.util.*;

public class DSA02031_GHEP_CHU_CAI {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        int n = in.next().charAt(0) - 'A' + 1;
        generate(new char[n], new boolean[n], 0);
    }

    static boolean vowel(char c) {
        return c == 'A' || c == 'E';
    }

    static void generate(char[] a, boolean[] used, int p) {
        if (p == a.length) {
            out.println(new String(a));
            return;
        }
        for (int i = 0; i < a.length; i++)
            if (!used[i]) {
                char c = (char) ('A' + i);
                if (p >= 2 && vowel(a[p - 1]) && !vowel(a[p - 2]) && !vowel(c)) continue;
                used[i] = true;
                a[p] = c;
                generate(a, used, p + 1);
                used[i] = false;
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
