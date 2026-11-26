// DSA07001 - NGĂN XẾP 1
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07001%20-%20NG%C4%82N%20X%E1%BA%BEP%201.cpp
import java.io.*;
import java.util.*;

public class DSA07001_NGAN_XEP_1 {
    static final FastScanner in = new FastScanner();
    static final PrintWriter out =
            new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

    public static void main(String[] args) throws Exception {
        solve();
        out.flush();
    }

    static void solve() throws Exception {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        String command;
        while ((command = in.next()) != null) {
            if (command.equals("push")) stack.addLast(in.nextInt());
            else if (command.equals("pop")) {
                if (!stack.isEmpty()) stack.removeLast();
            } else if (command.equals("show")) {
                if (stack.isEmpty()) out.print("empty");
                else for (int v : stack) out.print(v + " ");
                out.println();
            }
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
