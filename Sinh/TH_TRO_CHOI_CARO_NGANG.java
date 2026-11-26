// TH_CaroNgang - TRÒ CHƠI CARO “NGANG”
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/TR%C3%92%20CH%C6%A0I%20CARO%20%E2%80%9CNGANG%E2%80%9D.cpp
import java.io.*;
import java.util.*;

public class TH_TRO_CHOI_CARO_NGANG {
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
        winner = in.next().charAt(0);
        generate(new char[n], 0);
    }

    static char winner;

    static void generate(char[] a, int p) {
        if (p == a.length) {
            int x = 0, o = 0, run = 0;
            char previous = 0;
            for (char c : a) {
                run = c == previous ? run + 1 : 1;
                previous = c;
                if (c == 'X') x = Math.max(x, run);
                else o = Math.max(o, run);
            }
            if ((winner == 'X' && x >= 5 && x > o) || (winner == 'O' && o >= 5 && o > x))
                out.println(new String(a));
            return;
        }
        for (char c : new char[] {'O', 'X'}) {
            a[p] = c;
            generate(a, p + 1);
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
