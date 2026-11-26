// DSA02041 - BIẾN ĐỔI VỀ 1
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02041%20-%20BI%E1%BA%BEN%20%C4%90%E1%BB%94I%20V%E1%BB%80%201.cpp
// Bài thuộc dãy mã DSA02; dùng đệ quy có nhớ thay cho BFS lặp trạng thái.
import java.io.*;
import java.util.*;

public class DSA02041_BIEN_DOI_VE_1 {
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
        out.print(steps(in.nextInt()));
    }

    static Map<Integer, Integer> memo = new HashMap<>();

    static int steps(int n) {
        if (n <= 1) return 0;
        if (memo.containsKey(n)) return memo.get(n);
        int answer = n - 1;
        if (n >= 2) answer = Math.min(answer, n % 2 + 1 + steps(n / 2));
        if (n >= 3) answer = Math.min(answer, n % 3 + 1 + steps(n / 3));
        memo.put(n, answer);
        return answer;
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
