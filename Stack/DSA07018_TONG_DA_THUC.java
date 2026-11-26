// DSA07018 - TỔNG ĐA THỨC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07018%20-%20T%E1%BB%94NG%20%C4%90A%20TH%E1%BB%A8C.cpp
// Giữ bài trong nhóm mã DSA07 của nguồn; cộng đa thức bằng bảng hệ số.
import java.io.*;
import java.util.*;

public class DSA07018_TONG_DA_THUC {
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
        TreeMap<Integer, Long> terms = new TreeMap<>(Collections.reverseOrder());
        java.util.regex.Pattern pattern =
                java.util.regex.Pattern.compile("(\\d+)\\s*\\*\\s*x\\s*\\^\\s*(\\d+)");
        for (int line = 0; line < 2; line++) {
            java.util.regex.Matcher match = pattern.matcher(in.nextLine());
            while (match.find())
                terms.merge(
                        Integer.parseInt(match.group(2)),
                        Long.parseLong(match.group(1)),
                        Long::sum);
        }
        StringJoiner result = new StringJoiner(" + ");
        for (Map.Entry<Integer, Long> term : terms.entrySet())
            if (term.getValue() != 0) result.add(term.getValue() + "*x^" + term.getKey());
        out.print(result);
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
