// DSA07024 - GHÉP VÁN GỖ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07024%20-%20GH%C3%89P%20V%C3%81N%20G%E1%BB%96.cpp
// Chỉ cưa ngang theo cạnh của một miếng gỗ: chọn h khi bề rộng >= h.
import java.io.*;
import java.util.*;

public class DSA07024_GHEP_VAN_GO {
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
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        int[] stack = new int[n + 1];
        int size = 0, best = 0;
        for (int i = 0; i <= n; i++) {
            int current = i == n ? 0 : a[i];
            while (size > 0 && a[stack[size - 1]] >= current) {
                int h = a[stack[--size]], width = size == 0 ? i : i - stack[size - 1] - 1;
                if (width >= h) best = Math.max(best, h);
            }
            stack[size++] = i;
        }
        out.print(best);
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
