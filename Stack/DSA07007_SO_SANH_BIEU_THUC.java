// DSA07007 - SO SÁNH BIỂU THỨC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07007%20-%20SO%20S%C3%81NH%20BI%E1%BB%82U%20TH%E1%BB%A8C.cpp
import java.io.*;
import java.util.*;

public class DSA07007_SO_SANH_BIEU_THUC {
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
        out.print(normalize(in.next()).equals(normalize(in.next())) ? "YES" : "NO");
    }

    static String normalize(String s) {
        ArrayDeque<Integer> signs = new ArrayDeque<>();
        signs.push(1);
        int sign = 1;
        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == '+') sign = 1;
            else if (c == '-') sign = -1;
            else if (c == '(') {
                signs.push(signs.peek() * sign);
                sign = 1;
            } else if (c == ')') signs.pop();
            else if (!Character.isWhitespace(c)) {
                int effective = signs.peek() * sign;
                if (effective < 0) result.append('-');
                else if (result.length() > 0) result.append('+');
                result.append(c);
                sign = 1;
            }
        }
        return result.toString();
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
