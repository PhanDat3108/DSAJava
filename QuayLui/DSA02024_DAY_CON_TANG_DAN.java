// DSA02024 - DÃY CON TĂNG DẦN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02024%20-%20D%C3%83Y%20CON%20T%C4%82NG%20D%E1%BA%A6N.cpp
// Dãy tăng được hiểu là tăng chặt; sắp kết quả theo thứ tự từ điển của chuỗi.
import java.io.*;
import java.util.*;

public class DSA02024_DAY_CON_TANG_DAN {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        int n = in.nextInt();
        a = new int[n];
        results.clear();
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        search(0, new ArrayList<>());
        Collections.sort(results);
        for (String s : results) out.println(s);
    }

    static int[] a;
    static List<String> results = new ArrayList<>();

    static void search(int start, List<Integer> path) {
        if (path.size() >= 2) {
            StringJoiner s = new StringJoiner(" ");
            for (int v : path) s.add("" + v);
            results.add(s.toString());
        }
        for (int i = start; i < a.length; i++)
            if (path.isEmpty() || a[i] > path.get(path.size() - 1)) {
                path.add(a[i]);
                search(i + 1, path);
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
