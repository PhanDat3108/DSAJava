// TH_NgoacVuongLonNhat - SỐ LƯỢNG DẤU NGOẶC VUÔNG LỚN NHẤT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/S%E1%BB%90%20L%C6%AF%E1%BB%A2NG%20D%E1%BA%A4U%20NGO%E1%BA%B6C%20VU%C3%94NG%20L%E1%BB%9AN%20NH%E1%BA%A4T.cpp
import java.io.*;
import java.util.*;

public class TH_SO_LUONG_DAU_NGOAC_VUONG_LON_NHAT {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        String s = in.next();
        int[] prefix = new int[s.length() + 1];
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            prefix[i + 1] = prefix[i] + (c == '[' ? 1 : 0);
            if ((c == ')' || c == ']')
                    && stack.peek() >= 0
                    && s.charAt(stack.peek()) == (c == ')' ? '(' : '[')) {
                stack.pop();
                best = Math.max(best, prefix[i + 1] - prefix[stack.peek() + 1]);
            } else stack.push(i);
        }
        out.println(best);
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
