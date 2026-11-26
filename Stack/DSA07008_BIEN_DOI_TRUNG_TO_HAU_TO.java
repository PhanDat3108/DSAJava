// DSA07008 - BIẾN ĐỔI TRUNG TỐ - HẬU TỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07008%20-%20BI%E1%BA%BEN%20%C4%90%E1%BB%94I%20TRUNG%20T%E1%BB%90%20-%20H%E1%BA%ACU%20T%E1%BB%90.cpp
// Lũy thừa ^ kết hợp từ phải sang trái.
import java.io.*;
import java.util.*;

public class DSA07008_BIEN_DOI_TRUNG_TO_HAU_TO {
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
        StringBuilder result = new StringBuilder();
        ArrayDeque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') stack.push(c);
            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') result.append(stack.pop());
                if (!stack.isEmpty()) stack.pop();
            } else if (priority(c) > 0) {
                while (!stack.isEmpty()
                        && stack.peek() != '('
                        && (priority(stack.peek()) > priority(c)
                                || (priority(stack.peek()) == priority(c) && c != '^')))
                    result.append(stack.pop());
                stack.push(c);
            } else result.append(c);
        }
        while (!stack.isEmpty()) {
            char c = stack.pop();
            if (c != '(') result.append(c);
        }
        out.print(result);
    }

    static int priority(char c) {
        if (c == '^') return 3;
        if (c == '*' || c == '/') return 2;
        if (c == '+' || c == '-') return 1;
        return 0;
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
