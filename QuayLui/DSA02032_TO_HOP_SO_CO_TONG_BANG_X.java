// DSA02032 - TỔ HỢP SỐ CÓ TỔNG BẰNG X
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02032%20-%20T%E1%BB%94%20H%E1%BB%A2P%20S%E1%BB%90%20C%C3%93%20T%E1%BB%94NG%20B%E1%BA%B0NG%20X.cpp
import java.io.*;
import java.util.*;

public class DSA02032_TO_HOP_SO_CO_TONG_BANG_X {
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
        int n = in.nextInt(), target = in.nextInt();
        a = new int[n];
        results.clear();
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        Arrays.sort(a);
        search(0, target, new ArrayList<>());
        if (results.isEmpty()) out.print(-1);
        else {
            out.print(results.size() + " ");
            for (String s : results) out.print(s);
        }
    }

    static int[] a;
    static List<String> results = new ArrayList<>();

    static void search(int start, int remaining, List<Integer> path) {
        if (remaining == 0) {
            StringJoiner s = new StringJoiner(" ", "{", "} ");
            for (int v : path) s.add(Integer.toString(v));
            results.add(s.toString());
            return;
        }
        for (int i = start; i < a.length && a[i] <= remaining; i++) {
            if (a[i] <= 0 || (i > start && a[i] == a[i - 1])) continue;
            path.add(a[i]);
            search(i, remaining - a[i], path);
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
