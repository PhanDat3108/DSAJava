// DSA07006 - XÓA DẤU NGOẶC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07006%20-%20X%C3%93A%20D%E1%BA%A4U%20NGO%E1%BA%B6C.cpp
import java.io.*;
import java.util.*;

public class DSA07006_XOA_DAU_NGOAC {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        s = in.next();
        pairs.clear();
        results.clear();
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') stack.push(i);
            else if (s.charAt(i) == ')') pairs.add(new int[] {stack.pop(), i});
        }
        search(0, false, new boolean[s.length()]);
        for (String result : results) out.println(result);
    }

    static String s;
    static List<int[]> pairs = new ArrayList<>();
    static TreeSet<String> results = new TreeSet<>();

    static void search(int p, boolean removed, boolean[] skip) {
        if (p == pairs.size()) {
            if (removed) {
                StringBuilder result = new StringBuilder();
                for (int i = 0; i < s.length(); i++) if (!skip[i]) result.append(s.charAt(i));
                results.add(result.toString());
            }
            return;
        }
        search(p + 1, removed, skip);
        int[] pair = pairs.get(p);
        skip[pair[0]] = skip[pair[1]] = true;
        search(p + 1, true, skip);
        skip[pair[0]] = skip[pair[1]] = false;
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
