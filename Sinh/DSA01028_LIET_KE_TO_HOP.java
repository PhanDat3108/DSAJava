// DSA01028 - LIỆT KÊ TỔ HỢP
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01028%20-%20LI%E1%BB%86T%20K%C3%8A%20T%E1%BB%94%20H%E1%BB%A2P.cpp
import java.io.*;
import java.util.*;

public class DSA01028_LIET_KE_TO_HOP {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        int n = in.nextInt(), k = in.nextInt();
        TreeSet<Integer> set = new TreeSet<>();
        for (int i = 0; i < n; i++) set.add(in.nextInt());
        Integer[] values = set.toArray(new Integer[0]);
        if (k > values.length) return;
        int[] a = new int[k];
        for (int i = 0; i < k; i++) a[i] = i + 1;
        do {
            for (int v : a) out.print(values[v - 1] + " ");
            out.println();
        } while (nextCombination(a, values.length));
    }

    static boolean nextCombination(int[] a, int n) {
        int k = a.length, i = k - 1;
        while (i >= 0 && a[i] == n - k + i + 1) i--;
        if (i < 0) {
            for (int j = 0; j < k; j++) a[j] = j + 1;
            return false;
        }
        a[i]++;
        for (int j = i + 1; j < k; j++) a[j] = a[j - 1] + 1;
        return true;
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
