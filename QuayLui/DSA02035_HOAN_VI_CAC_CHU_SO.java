// DSA02035 - HOÁN VỊ CÁC CHỮ SỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02035%20-%20HO%C3%81N%20V%E1%BB%8A%20C%C3%81C%20CH%E1%BB%AE%20S%E1%BB%90.cpp
import java.io.*;
import java.util.*;

public class DSA02035_HOAN_VI_CAC_CHU_SO {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        int n = in.nextInt(), k = in.nextInt();
        values = new String[n];
        for (int i = 0; i < n; i++) values[i] = in.next();
        best = Long.MAX_VALUE;
        search(new int[k], new boolean[k], 0);
        out.print(best);
    }

    static String[] values;
    static long best;

    static void search(int[] order, boolean[] used, int p) {
        if (p == order.length) {
            long low = Long.MAX_VALUE, high = Long.MIN_VALUE;
            for (String s : values) {
                long value = 0;
                for (int i : order) value = value * 10 + s.charAt(i) - '0';
                low = Math.min(low, value);
                high = Math.max(high, value);
            }
            best = Math.min(best, high - low);
            return;
        }
        for (int i = 0; i < order.length; i++)
            if (!used[i]) {
                used[i] = true;
                order[p] = i;
                search(order, used, p + 1);
                used[i] = false;
            }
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
