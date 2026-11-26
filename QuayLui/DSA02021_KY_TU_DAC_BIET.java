// DSA02021 - KÝ TỰ ĐẶC BIỆT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02021%20-%20K%C3%9D%20T%E1%BB%B0%20%C4%90%E1%BA%B6C%20BI%E1%BB%86T.cpp
// Truy ngược phép nhân đôi và xoay ký tự cuối; tránh chỉ số chưa khởi tạo trong C++.
import java.io.*;
import java.util.*;

public class DSA02021_KY_TU_DAC_BIET {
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
        long position = in.nextLong();
        while (position > s.length()) {
            long half = s.length();
            while (half <= (position - 1) / 2) half *= 2;
            position = position == half + 1 ? half : position - half - 1;
        }
        out.print(s.charAt((int) position - 1));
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
