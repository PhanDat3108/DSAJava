// DSA07017 - PHẦN TỬ BÊN PHẢI NHỎ HƠN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07017%20-%20PH%E1%BA%A6N%20T%E1%BB%AC%20B%C3%8AN%20PH%E1%BA%A2I%20NH%E1%BB%8E%20H%C6%A0N.cpp
import java.io.*;
import java.util.*;

public class DSA07017_PHAN_TU_BEN_PHAI_NHO_HON {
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
        int[] a = new int[n], greater = new int[n], smaller = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && a[stack.peek()] <= a[i]) stack.pop();
            greater[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        stack.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() >= a[i]) stack.pop();
            smaller[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(a[i]);
        }
        for (int i = 0; i < n; i++) out.print((greater[i] < 0 ? -1 : smaller[greater[i]]) + " ");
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
