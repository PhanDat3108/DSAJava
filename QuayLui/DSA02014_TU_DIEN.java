// DSA02014 - TỪ ĐIỂN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02014%20-%20T%E1%BB%AA%20%C4%90I%E1%BB%82N.cpp
// Giữ thứ tự duyệt của nguồn; cắt nhánh không phải tiền tố từ điển.
import java.io.*;
import java.util.*;

public class DSA02014_TU_DIEN {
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
        int k = in.nextInt();
        n = in.nextInt();
        m = in.nextInt();
        words.clear();
        prefixes.clear();
        results.clear();
        for (int i = 0; i < k; i++) {
            String word = in.next();
            words.add(word);
            for (int j = 1; j <= word.length(); j++) prefixes.add(word.substring(0, j));
        }
        a = new String[n][m];
        used = new boolean[n][m];
        for (int i = 0; i < n; i++) for (int j = 0; j < m; j++) a[i][j] = in.next();
        for (int i = 0; i < n; i++) for (int j = 0; j < m; j++) search(i, j, "");
        if (results.isEmpty()) out.print(-1);
        else for (String s : results) out.print(s + " ");
    }

    static int n, m;
    static String[][] a;
    static boolean[][] used;
    static Set<String> words = new HashSet<>(), prefixes = new HashSet<>();
    static List<String> results = new ArrayList<>();

    static void search(int r, int c, String prefix) {
        String s = prefix + a[r][c];
        if (!prefixes.contains(s)) return;
        if (words.contains(s)) results.add(s);
        used[r][c] = true;
        for (int dr = -1; dr <= 1; dr++)
            for (int dc = -1; dc <= 1; dc++) {
                int x = r + dr, y = c + dc;
                if (x >= 0 && x < n && y >= 0 && y < m && !used[x][y]) search(x, y, s);
            }
        used[r][c] = false;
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
