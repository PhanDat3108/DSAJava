// DSA07045 - GÕ BÀN PHÍM
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07045%20-%20G%C3%95%20B%C3%80N%20PH%C3%8DM.cpp
import java.io.*;
import java.util.*;

public class DSA07045_GO_BAN_PHIM {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        String s = in.next();
        StringBuilder left = new StringBuilder();
        ArrayDeque<Character> right = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '<') {
                if (left.length() > 0) {
                    right.push(left.charAt(left.length() - 1));
                    left.setLength(left.length() - 1);
                }
            } else if (c == '>') {
                if (!right.isEmpty()) left.append(right.pop());
            } else if (c == '-') {
                if (left.length() > 0) left.setLength(left.length() - 1);
            } else left.append(c);
        }
        while (!right.isEmpty()) left.append(right.pop());
        out.println(left);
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
