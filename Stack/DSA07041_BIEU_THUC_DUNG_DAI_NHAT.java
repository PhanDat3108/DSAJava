// DSA07041 - BIỂU THỨC ĐÚNG DÀI NHẤT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07041%20-%20BI%E1%BB%82U%20TH%E1%BB%A8C%20%C4%90%C3%9ANG%20D%C3%80I%20NH%E1%BA%A4T.cpp
// Đếm dãy con ngoặc đúng không bắt buộc liên tiếp, khác DSA07021.
import java.io.*;
import java.util.*;

public class DSA07041_BIEU_THUC_DUNG_DAI_NHAT {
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
        String s = in.next();
        int open = 0, pairs = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') open++;
            else if (open > 0) {
                open--;
                pairs++;
            }
        }
        out.print(2 * pairs);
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
