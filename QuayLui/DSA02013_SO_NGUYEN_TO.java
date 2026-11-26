// DSA02013 - SỐ NGUYÊN TỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02013%20-%20S%E1%BB%90%20NGUY%C3%8AN%20T%E1%BB%90.cpp
import java.io.*;
import java.util.*;

public class DSA02013_SO_NGUYEN_TO {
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
        count = in.nextInt();
        int p = in.nextInt(), sum = in.nextInt();
        primes.clear();
        results.clear();
        boolean[] composite = new boolean[sum + 1];
        for (int i = 2; i <= sum; i++) {
            if (composite[i]) continue;
            if (i > p) primes.add(i);
            for (long j = (long) i * i; j <= sum; j += i) composite[(int) j] = true;
        }
        search(0, sum, new ArrayList<>());
        out.println(results.size());
        for (String s : results) out.println(s);
    }

    static int count;
    static List<Integer> primes = new ArrayList<>();
    static List<String> results = new ArrayList<>();

    static void search(int start, int remain, List<Integer> path) {
        if (path.size() == count) {
            if (remain == 0) {
                StringJoiner s = new StringJoiner(" ");
                for (int v : path) s.add("" + v);
                results.add(s.toString());
            }
            return;
        }
        for (int i = start; i < primes.size() && primes.get(i) <= remain; i++) {
            path.add(primes.get(i));
            search(i + 1, remain - primes.get(i), path);
            path.remove(path.size() - 1);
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
