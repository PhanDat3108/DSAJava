// DSA02016 - SẮP XẾP QUÂN HẬU 1
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02016%20-%20S%E1%BA%AEP%20X%E1%BA%BEP%20QU%C3%82N%20H%E1%BA%ACU%201.cpp

import java.util.Scanner;

public class DSA02016_SAP_XEP_QUAN_HAU_1 {
    public static int N;
    public static long answer;
    public static int[][] board;
    public static boolean[] cols, down, up;

    public static void xuLy(Scanner sc) {
        N = sc.nextInt();
        answer = 0;
        cols = new boolean[N];
        down = new boolean[2 * N];
        up = new boolean[2 * N];
        backtrack(0, 0);
        System.out.print(answer);
    }

    public static void backtrack(int row, long sum) {
        if (row == N) {
            answer++;
            return;
        }
        for (int c = 0; c < N; c++) {
            if (!cols[c] && !down[row + c] && !up[row - c + N]) {
                cols[c] = down[row + c] = up[row - c + N] = true;
                backtrack(row + 1, sum + 0);
                cols[c] = down[row + c] = up[row - c + N] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T > 0) {
            T--;
            xuLy(sc);
            System.out.println();
        }
    }
}
