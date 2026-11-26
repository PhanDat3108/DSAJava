// TỔNG CÁC SỐ TỰ NHIÊN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/T%E1%BB%94NG%20C%C3%81C%20S%E1%BB%90%20T%E1%BB%B0%20NHI%C3%8AN.cpp
import java.io.*;
import java.util.*;

public class TH_TONG_CAC_SO_TU_NHIEN {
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
