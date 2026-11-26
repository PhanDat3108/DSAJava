// DSA02039 - PHÂN TÍCH SỐ 2
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02039%20-%20PH%C3%82N%20T%C3%8DCH%20S%E1%BB%90%202.cpp
import java.io.*;
import java.util.*;

public class DSA02039_PHAN_TICH_SO_2 {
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
        results.clear();
        partition(n, n, new ArrayList<>());
        out.println(results.size());
        for (String s : results) out.print(s + " ");
    }

    static List<String> results = new ArrayList<>();

    static void partition(int remaining, int limit, List<Integer> path) {
        if (remaining == 0) {
            StringJoiner line = new StringJoiner(" ", "(", ")");
            for (int v : path) line.add(Integer.toString(v));
            results.add(line.toString());
            return;
        }
        for (int v = Math.min(limit, remaining); v >= 1; v--) {
            path.add(v);
            partition(remaining - v, v, path);
            path.remove(path.size() - 1);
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
