// DSA01024 - ĐẶT TÊN - 1
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01024%20-%20%C4%90%E1%BA%B6T%20T%C3%8AN%20-%201.cpp
import java.io.*;
import java.util.*;

public class DSA01024_DAT_TEN_1 {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        int n = in.nextInt(), k = in.nextInt();
        TreeSet<String> names = new TreeSet<>();
        for (int i = 0; i < n; i++) names.add(in.next());
        String[] values = names.toArray(new String[0]);
        choose(values, k, 0, new ArrayList<>());
    }

    static void choose(String[] values, int k, int start, List<String> path) {
        if (path.size() == k) {
            out.println(String.join(" ", path));
            return;
        }
        for (int i = start; i <= values.length - (k - path.size()); i++) {
            path.add(values[i]);
            choose(values, k, i + 1, path);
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
