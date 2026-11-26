// DSA02017 - SẮP XẾP QUÂN HẬU 2
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02017%20-%20S%E1%BA%AEP%20X%E1%BA%BEP%20QU%C3%82N%20H%E1%BA%ACU%202.cpp
import java.io.*;
import java.util.*;

public class DSA02017_SAP_XEP_QUAN_HAU_2 {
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
        n = 8;
        answer = Long.MIN_VALUE;
        board = new int[n][n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) board[i][j] = in.nextInt();
        cols = new boolean[n];
        down = new boolean[2 * n];
        up = new boolean[2 * n];
        search(0, 0);
        out.print(answer);
    }

    static int n;
    static long answer;
    static int[][] board;
    static boolean[] cols, down, up;

    static void search(int row, long sum) {
        if (row == n) {
            answer = Math.max(answer, sum);
            return;
        }
        for (int c = 0; c < n; c++)
            if (!cols[c] && !down[row + c] && !up[row - c + n]) {
                cols[c] = down[row + c] = up[row - c + n] = true;
                search(row + 1, sum + board[row][c]);
                cols[c] = down[row + c] = up[row - c + n] = false;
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
