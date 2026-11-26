// TH_NhiPhanDoiXungChan - XÂU NHỊ PHÂN ĐỐI XỨNG ĐỘ DÀI CHẴN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/X%C3%82U%20NH%E1%BB%8A%20PH%C3%82N%20%C4%90%E1%BB%90I%20X%E1%BB%A8NG%20%C4%90%E1%BB%98%20D%C3%80I%20CH%E1%BA%B4N.cpp
import java.io.*;
import java.util.*;

public class TH_XAU_NHI_PHAN_DOI_XUNG_DO_DAI_CHAN {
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
        for (int half = 1; half <= n / 2; half++) generate(new char[half], 0);
    }

    static void generate(char[] a, int p) {
        if (p == a.length) {
            String s = new String(a);
            out.print(s + new StringBuilder(s).reverse() + " ");
            return;
        }
        for (char c = '0'; c <= '1'; c++) {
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
