// DSA01018 - TẬP CON LIỀN KỀ PHÍA TRƯỚC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01018%20-%20T%E1%BA%ACP%20CON%20LI%E1%BB%80N%20K%E1%BB%80%20PH%C3%8DA%20TR%C6%AF%E1%BB%9AC.cpp
import java.io.*;
import java.util.*;

public class DSA01018_TAP_CON_LIEN_KE_PHIA_TRUOC {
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
        for (int j = 0; j < k; j++) a[j] = in.nextInt();
        int i = k - 1;
        while (i >= 0 && a[i] == (i == 0 ? 1 : a[i - 1] + 1)) i--;
        if (i >= 0) a[i]--;
        for (int j = i + 1; j < k; j++) a[j] = n - k + j + 1;
        for (int v : a) out.print(v + " ");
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
