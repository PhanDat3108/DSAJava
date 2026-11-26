// DSA07030 - HÌNH CHỮ NHẬT 0-1
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07030%20-%20H%C3%8CNH%20CH%E1%BB%AE%20NH%E1%BA%ACT%200-1.cpp
import java.io.*;
import java.util.*;

public class DSA07030_HINH_CHU_NHAT_0_1 {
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
        int n = in.nextInt(), m = in.nextInt();
        int[] heights = new int[m];
        long best = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) heights[j] = in.nextInt() == 0 ? 0 : heights[j] + 1;
            best = Math.max(best, rectangle(heights));
        }
        out.print(best);
    }

    static long rectangle(int[] heights) {
        int[] stack = new int[heights.length + 1];
        int size = 0;
        long best = 0;
        for (int i = 0; i <= heights.length; i++) {
            int current = i == heights.length ? 0 : heights[i];
            while (size > 0 && heights[stack[size - 1]] >= current) {
                int h = heights[stack[--size]];
                int width = size == 0 ? i : i - stack[size - 1] - 1;
                best = Math.max(best, (long) h * width);
            }
            stack[size++] = i;
        }
        return best;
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
