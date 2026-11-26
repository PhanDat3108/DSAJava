// DSA01015 - TÌM BỘI SỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01015%20-%20T%C3%8CM%20B%E1%BB%98I%20S%E1%BB%90.cpp
// Sinh theo độ dài bằng BFS phần dư; chỉ giữ tối đa n trạng thái.
import java.io.*;
import java.util.*;

public class DSA01015_TIM_BOI_SO {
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
        int[] parent = new int[n];
        char[] digit = new char[n];
        Arrays.fill(parent, -2);
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        int first = 9 % n;
        parent[first] = -1;
        digit[first] = '9';
        queue.add(first);
        while (parent[0] == -2) {
            int r = queue.remove();
            for (int d : new int[] {0, 9}) {
                int next = (int) (((long) r * 10 + d) % n);
                if (parent[next] != -2) continue;
                parent[next] = r;
                digit[next] = (char) ('0' + d);
                queue.add(next);
            }
        }
        StringBuilder answer = new StringBuilder();
        for (int r = 0; r != -1; r = parent[r]) answer.append(digit[r]);
        out.print(answer.reverse());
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
