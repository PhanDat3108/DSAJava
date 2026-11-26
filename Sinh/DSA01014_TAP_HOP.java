// DSA01014 - TẬP HỢP
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01014%20-%20T%E1%BA%ACP%20H%E1%BB%A2P.cpp
import java.io.*;
import java.util.*;

public class DSA01014_TAP_HOP {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        while (true) {
            String token = in.next();
            if (token == null) return;
            int n = Integer.parseInt(token), k = in.nextInt(), sum = in.nextInt();
            if (n == 0 && k == 0 && sum == 0) return;
            out.println(count(1, n, k, sum));
        }
    }

    static long count(int start, int n, int k, int sum) {
        if (k == 0) return sum == 0 ? 1 : 0;
        if (sum < 0 || n - start + 1 < k) return 0;
        long answer = 0;
        for (int v = start; v <= n - k + 1; v++) answer += count(v + 1, n, k - 1, sum - v);
        return answer;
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
