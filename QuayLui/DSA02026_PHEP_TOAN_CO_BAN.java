// DSA02026 - PHÉP TOÁN CƠ BẢN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02026%20-%20PH%C3%89P%20TO%C3%81N%20C%C6%A0%20B%E1%BA%A2N.cpp
import java.io.*;
import java.util.*;

public class DSA02026_PHEP_TOAN_CO_BAN {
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
        String left = in.next(), op = in.next(), right = in.next();
        in.next();
        String result = in.next();
        for (int x = 10; x <= 99; x++)
            if (matches(left, x)) {
                for (char sign : new char[] {'+', '-'})
                    if (op.equals("?") || op.charAt(0) == sign) {
                        for (int y = 10; y <= 99; y++)
                            if (matches(right, y)) {
                                int z = sign == '+' ? x + y : x - y;
                                if (z >= 10 && z <= 99 && matches(result, z)) {
                                    out.print(x + " " + sign + " " + y + " = " + z);
                                    return;
                                }
                            }
                    }
            }
        out.print("WRONG PROBLEM!");
    }

    static boolean matches(String pattern, int number) {
        String s = Integer.toString(number);
        for (int i = 0; i < 2; i++)
            if (pattern.charAt(i) != '?' && pattern.charAt(i) != s.charAt(i)) return false;
        return true;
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
