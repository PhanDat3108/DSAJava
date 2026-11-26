// TH_ToHopNguoc - TỔ HỢP “NGƯỢC”
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/T%E1%BB%94%20H%E1%BB%A2P%20%E2%80%9CNG%C6%AF%E1%BB%A2C%E2%80%9D.cpp
import java.io.*;
import java.util.*;

public class TH_TO_HOP_NGUOC {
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
        int n = in.nextInt(), k = in.nextInt();
        int[] a = new int[k];
        if (k > n) return;
        for (int i = 0; i < k; i++) a[i] = n - k + i + 1;
        while (true) {
            for (int v : a) out.print(v + " ");
            out.println();
            int p = k - 1;
            while (p >= 0 && a[p] == (p == 0 ? 1 : a[p - 1] + 1)) p--;
            if (p < 0) break;
            a[p]--;
            for (int i = p + 1; i < k; i++) a[i] = n - k + i + 1;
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
