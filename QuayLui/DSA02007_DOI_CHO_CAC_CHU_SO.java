// DSA02007 - ĐỔI CHỖ CÁC CHỮ SỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02007%20-%20%C4%90%E1%BB%94I%20CH%E1%BB%96%20C%C3%81C%20CH%E1%BB%AE%20S%E1%BB%90.cpp
import java.io.*;
import java.util.*;

public class DSA02007_DOI_CHO_CAC_CHU_SO {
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
        int k = in.nextInt();
        char[] a = in.next().toCharArray();
        best = new String(a);
        search(a, 0, k);
        out.print(best);
    }

    static String best;

    static void search(char[] a, int p, int left) {
        String current = new String(a);
        if (current.compareTo(best) > 0) best = current;
        if (left == 0 || p == a.length) return;
        char largest = a[p];
        for (int i = p + 1; i < a.length; i++) largest = (char) Math.max(largest, a[i]);
        if (largest == a[p]) {
            search(a, p + 1, left);
            return;
        }
        // Thử mọi vị trí chứa chữ số lớn nhất; một lựa chọn tham lam có thể bỏ sót đáp án.
        for (int i = a.length - 1; i > p; i--)
            if (a[i] == largest) {
                char t = a[p];
                a[p] = a[i];
                a[i] = t;
                search(a, p + 1, left - 1);
                t = a[p];
                a[p] = a[i];
                a[i] = t;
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
