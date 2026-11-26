// TH_SoMayManTiepTheo - SỐ MAY MẮN TIẾP THEO
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/S%E1%BB%90%20MAY%20M%E1%BA%AEN%20TI%E1%BA%BEP%20THEO.cpp
import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class TH_SO_MAY_MAN_TIEP_THEO {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        long a = in.nextLong(), b = in.nextLong();
        bound = b;
        lucky.clear();
        generate(0);
        Collections.sort(lucky);
        BigInteger answer = BigInteger.ZERO;
        for (long v : lucky) {
            if (v < a) continue;
            long end = Math.min(v, b);
            answer = answer.add(BigInteger.valueOf(end - a + 1).multiply(BigInteger.valueOf(v)));
            if (end == b) break;
            a = end + 1;
        }
        out.println(answer);
    }

    static long bound;
    static List<Long> lucky = new ArrayList<>();

    static void generate(long value) {
        if (value > 0) lucky.add(value);
        if (value >= bound) return;
        for (int d : new int[] {4, 7})
            if (value <= (Long.MAX_VALUE - d) / 10) generate(value * 10 + d);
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
