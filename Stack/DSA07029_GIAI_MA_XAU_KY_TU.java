// DSA07029 - GIẢI MÃ XÂU KÝ TỰ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07029%20-%20GI%E1%BA%A2I%20M%C3%83%20X%C3%82U%20K%C3%9D%20T%E1%BB%B0.cpp
import java.io.*;
import java.util.*;

public class DSA07029_GIAI_MA_XAU_KY_TU {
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
        ArrayDeque<StringBuilder> strings = new ArrayDeque<>();
        ArrayDeque<Integer> counts = new ArrayDeque<>();
        StringBuilder current = new StringBuilder();
        int number = 0;
        boolean hasNumber = false;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                number = number * 10 + c - '0';
                hasNumber = true;
            } else if (c == '[') {
                strings.push(current);
                counts.push(hasNumber ? number : 1);
                current = new StringBuilder();
                number = 0;
                hasNumber = false;
            } else if (c == ']') {
                StringBuilder prefix = strings.pop();
                int times = counts.pop();
                for (int i = 0; i < times; i++) prefix.append(current);
                current = prefix;
            } else current.append(c);
        }
        out.print(current);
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
