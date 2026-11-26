// SẮP XẾP QUÂN HẬU
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/S%E1%BA%AEP%20X%E1%BA%BEP%20QU%C3%82N%20H%E1%BA%ACU.cpp

import java.util.Scanner;

public class TH_SAP_XEP_QUAN_HAU {
    public static int caseNumber = 0;
    public static int N;
    public static long answer;
    public static int[][] board;
    public static boolean[] cols, down, up;

    public static void xuLy(Scanner sc) {
        N = 8;
        answer = Long.MIN_VALUE;
        board = new int[N][N];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                board[i][j] = sc.nextInt();
            }
        }
        cols = new boolean[N];
        down = new boolean[2 * N];
        up = new boolean[2 * N];
        backtrack(0, 0);
        System.out.print("Test " + (++caseNumber) + ": " + answer);
    }

    public static void backtrack(int row, long sum) {
        if (row == N) {
            answer = Math.max(answer, sum);
            return;
        }
        for (int c = 0; c < N; c++) {
            if (!cols[c] && !down[row + c] && !up[row - c + N]) {
                cols[c] = down[row + c] = up[row - c + N] = true;
                backtrack(row + 1, sum + board[row][c]);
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
