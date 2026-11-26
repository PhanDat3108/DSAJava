// DSA02009 - CHIA MẢNG
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02009%20-%20CHIA%20M%E1%BA%A2NG.cpp
// Mỗi phần tử chỉ được dùng một lần; cắt các nhánh có nhóm tương đương.
import java.io.*;
import java.util.*;

public class DSA02009_CHIA_MANG {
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
        a = new int[n];
        long sum = 0;
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
            sum += a[i];
        }
        if (k <= 0 || k > n || sum % k != 0) {
            out.print(0);
            return;
        }
        Arrays.sort(a);
        for (int l = 0, r = n - 1; l < r; l++, r--) {
            int t = a[l];
            a[l] = a[r];
            a[r] = t;
        }
        target = sum / k;
        if (a[0] > target) {
            out.print(0);
            return;
        }
        out.print(assign(0, new long[k], new int[k]) ? 1 : 0);
    }

    static int[] a;
    static long target;

    static boolean assign(int p, long[] sums, int[] sizes) {
        if (p == a.length) {
            for (int i = 0; i < sums.length; i++)
                if (sums[i] != target || sizes[i] == 0) return false;
            return true;
        }
        for (int i = 0; i < sums.length; i++) {
            boolean equivalent = false;
            for (int j = 0; j < i; j++)
                if (sums[j] == sums[i] && (sizes[j] == 0) == (sizes[i] == 0)) equivalent = true;
            if (equivalent || sums[i] + a[p] > target) continue;
            sums[i] += a[p];
            sizes[i]++;
            if (assign(p + 1, sums, sizes)) return true;
            sums[i] -= a[p];
            sizes[i]--;
        }
        return false;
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
