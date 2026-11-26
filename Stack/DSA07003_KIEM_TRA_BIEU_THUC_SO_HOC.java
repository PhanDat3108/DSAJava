// DSA07003 - KIỂM TRA BIỂU THỨC SỐ HỌC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07003%20-%20KI%E1%BB%82M%20TRA%20BI%E1%BB%82U%20TH%E1%BB%A8C%20S%E1%BB%90%20H%E1%BB%8CC.cpp
import java.io.*;
import java.util.*;

public class DSA07003_KIEM_TRA_BIEU_THUC_SO_HOC {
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
        String s = in.nextLine();
        ArrayDeque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c != ')') stack.push(c);
            else {
                boolean operator = false;
                while (!stack.isEmpty()) {
                    char top = stack.pop();
                    if ("+-*/".indexOf(top) >= 0) operator = true;
                    if (top == '(') break;
                }
                if (!operator) {
                    out.print("Yes");
                    return;
                }
            }
        }
        out.print("No");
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
