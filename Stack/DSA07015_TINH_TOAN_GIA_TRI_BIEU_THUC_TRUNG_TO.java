// DSA07015 - TÍNH TOÁN GIÁ TRỊ BIỂU THỨC TRUNG TỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07015%20-%20T%C3%8DNH%20TO%C3%81N%20GI%C3%81%20TR%E1%BB%8A%20BI%E1%BB%82U%20TH%E1%BB%A8C%20TRUNG%20T%E1%BB%90.cpp
import java.io.*;
import java.util.*;

public class DSA07015_TINH_TOAN_GIA_TRI_BIEU_THUC_TRUNG_TO {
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
        ArrayDeque<Long> numbers = new ArrayDeque<>();
        ArrayDeque<Character> operators = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                long value = 0;
                while (i < s.length() && Character.isDigit(s.charAt(i)))
                    value = value * 10 + s.charAt(i++) - '0';
                i--;
                numbers.push(value);
            } else if (c == '(') operators.push(c);
            else if (c == ')') {
                while (operators.peek() != '(') apply(numbers, operators.pop());
                operators.pop();
            } else {
                while (!operators.isEmpty()
                        && operators.peek() != '('
                        && priority(operators.peek()) >= priority(c))
                    apply(numbers, operators.pop());
                operators.push(c);
            }
        }
        while (!operators.isEmpty()) apply(numbers, operators.pop());
        out.print(numbers.peek());
    }

    static int priority(char c) {
        if (c == '^') return 3;
        if (c == '*' || c == '/') return 2;
        if (c == '+' || c == '-') return 1;
        return 0;
    }

    static long calculate(long a, long b, char op) {
        switch (op) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                return a / b;
            default:
                throw new IllegalArgumentException("Toán tử không hợp lệ: " + op);
        }
    }

    static void apply(ArrayDeque<Long> numbers, char op) {
        long right = numbers.pop(), left = numbers.pop();
        numbers.push(calculate(left, right, op));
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
