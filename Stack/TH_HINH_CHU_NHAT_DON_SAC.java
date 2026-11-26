// TH_HinhChuNhatDonSac - HÌNH CHỮ NHẬT ĐƠN SẮC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/H%C3%8CNH%20CH%E1%BB%AE%20NH%E1%BA%ACT%20%C4%90%C6%A0N%20S%E1%BA%AEC.cpp
import java.io.*;
import java.util.*;

public class TH_HINH_CHU_NHAT_DON_SAC {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        int height = in.nextInt(), n = in.nextInt();
        int[] a = new int[n], b = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
            b[i] = height - a[i];
        }
        out.println(Math.max(rectangle(a), rectangle(b)));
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
