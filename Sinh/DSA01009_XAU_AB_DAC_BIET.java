// DSA01009 - XÂU AB ĐẶC BIỆT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01009%20-%20X%C3%82U%20AB%20%C4%90%E1%BA%B6C%20BI%E1%BB%86T.cpp
import java.io.*;
import java.util.*;

public class DSA01009_XAU_AB_DAC_BIET {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        int n = in.nextInt();
        k = in.nextInt();
        results.clear();
        generate(new char[n], 0, 0, 0);
        out.println(results.size());
        for (String s : results) out.println(s);
    }

    static int k;
    static List<String> results = new ArrayList<>();

    static void generate(char[] a, int p, int run, int matches) {
        if (matches > 1) return;
        if (p == a.length) {
            if (matches == 1) results.add(new String(a));
            return;
        }
        a[p] = 'A';
        generate(a, p + 1, run + 1, matches + (run + 1 >= k ? 1 : 0));
        a[p] = 'B';
        generate(a, p + 1, 0, matches);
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
