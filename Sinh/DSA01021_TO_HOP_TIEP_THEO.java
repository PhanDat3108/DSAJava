// DSA01021 - TỔ HỢP TIẾP THEO
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01021%20-%20T%E1%BB%94%20H%E1%BB%A2P%20TI%E1%BA%BEP%20THEO.cpp
import java.io.*;
import java.util.*;

public class DSA01021_TO_HOP_TIEP_THEO {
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
        Set<Integer> old = new HashSet<>();
        for (int i = 0; i < k; i++) {
            a[i] = in.nextInt();
            old.add(a[i]);
        }
        if (!nextCombination(a, n)) {
            out.print(k);
            return;
        }
        int count = 0;
        for (int v : a) if (!old.contains(v)) count++;
        out.print(count);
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
