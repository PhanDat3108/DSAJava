// TH_LocPhatDoiXung - SỐ LỘC PHÁT ĐỐI XỨNG CHẴN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/S%E1%BB%90%20L%E1%BB%98C%20PH%C3%81T%20%C4%90%E1%BB%90I%20X%E1%BB%A8NG%20CH%E1%BA%B4N.cpp
import java.io.*;
import java.util.*;

public class TH_SO_LOC_PHAT_DOI_XUNG_CHAN {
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
        ArrayDeque<String> queue = new ArrayDeque<>();
        queue.add("6");
        queue.add("8");
        while (n-- > 0) {
            String s = queue.remove();
            out.print(s + new StringBuilder(s).reverse() + " ");
            queue.add(s + '6');
            queue.add(s + '8');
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
