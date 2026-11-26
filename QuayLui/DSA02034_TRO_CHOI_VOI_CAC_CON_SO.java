// DSA02034 - TRÒ CHƠI VỚI CÁC CON SỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02034%20-%20TR%C3%92%20CH%C6%A0I%20V%E1%BB%9AI%20C%C3%81C%20CON%20S%E1%BB%90.cpp
import java.io.*;
import java.util.*;

public class DSA02034_TRO_CHOI_VOI_CAC_CON_SO {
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
        int n = in.nextInt();
        generate(new int[n], new boolean[n + 1], 0);
    }

    static void generate(int[] a, boolean[] used, int p) {
        if (p == a.length) {
            for (int v : a) out.print(v);
            out.println();
            return;
        }
        for (int v = 1; v <= a.length; v++)
            if (!used[v] && (p == 0 || Math.abs(v - a[p - 1]) != 1)) {
                used[v] = true;
                a[p] = v;
                generate(a, used, p + 1);
                used[v] = false;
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
