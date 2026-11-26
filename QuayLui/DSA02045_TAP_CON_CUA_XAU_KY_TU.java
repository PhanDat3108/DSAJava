// DSA02045 - TẬP CON CỦA XÂU KÝ TỰ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02045%20-%20T%E1%BA%ACP%20CON%20C%E1%BB%A6A%20X%C3%82U%20K%C3%9D%20T%E1%BB%B0.cpp
import java.io.*;
import java.util.*;

public class DSA02045_TAP_CON_CUA_XAU_KY_TU {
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
        String s = in.next();
        results.clear();
        search(s, 0, new StringBuilder());
        Collections.sort(results);
        for (String v : results) out.print(v + " ");
    }

    static List<String> results = new ArrayList<>();

    static void search(String s, int p, StringBuilder path) {
        if (p == s.length()) {
            if (path.length() > 0) results.add(path.toString());
            return;
        }
        search(s, p + 1, path);
        path.append(s.charAt(p));
        search(s, p + 1, path);
        path.setLength(path.length() - 1);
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
