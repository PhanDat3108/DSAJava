// DSA02015 - LOẠI BỎ DẤU NGOẶC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02015%20-%20LO%E1%BA%A0I%20B%E1%BB%8E%20D%E1%BA%A4U%20NGO%E1%BA%B6C.cpp
import java.io.*;
import java.util.*;

public class DSA02015_LOAI_BO_DAU_NGOAC {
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
        String s = in.next();
        best = 0;
        results.clear();
        search(s, 0);
        if (results.isEmpty()) out.print(-1);
        else for (String v : results) out.print(v + " ");
    }

    static int best;
    static TreeSet<String> results = new TreeSet<>();

    static boolean valid(String s) {
        if (s.length() < 2) return false;
        int balance = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') balance++;
            else if (c == ')' && --balance < 0) return false;
        }
        return balance == 0;
    }

    static void search(String s, int start) {
        if (s.length() < best) return;
        if (valid(s)) {
            if (s.length() > best) {
                best = s.length();
                results.clear();
            }
            results.add(s);
            return;
        }
        for (int i = start; i < s.length(); i++) {
            if (s.charAt(i) != '(' && s.charAt(i) != ')') continue;
            if (i > start && s.charAt(i) == s.charAt(i - 1)) continue;
            search(s.substring(0, i) + s.substring(i + 1), i);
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
