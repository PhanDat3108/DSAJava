// DSA02005 - HOÁN VỊ XÂU KÝ TỰ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02005%20-%20HO%C3%81N%20V%E1%BB%8A%20X%C3%82U%20K%C3%9D%20T%E1%BB%B0.cpp
import java.io.*;
import java.util.*;

public class DSA02005_HOAN_VI_XAU_KY_TU {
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
        char[] a = in.next().toCharArray();
        Arrays.sort(a);
        generate(a, new boolean[a.length], new char[a.length], 0);
    }

    static void generate(char[] a, boolean[] used, char[] path, int p) {
        if (p == a.length) {
            out.print(new String(path) + " ");
            return;
        }
        for (int i = 0; i < a.length; i++)
            if (!used[i]) {
                used[i] = true;
                path[p] = a[i];
                generate(a, used, path, p + 1);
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
