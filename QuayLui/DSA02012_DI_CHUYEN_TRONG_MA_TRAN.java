// DSA02012 - DI CHUYỂN TRONG MA TRẬN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02012%20-%20DI%20CHUY%E1%BB%82N%20TRONG%20MA%20TR%E1%BA%ACN.cpp

import java.math.BigInteger;
import java.util.Scanner;

public class DSA02012_DI_CHUYEN_TRONG_MA_TRAN {
    public static BigInteger[][] memo;

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), m = sc.nextInt();
        for (int i = 0; i < N * m; i++) {
            sc.nextInt();
        }
        memo = new BigInteger[N + 1][m + 1];
        System.out.print(demDuongDi(N, m));
    }

    public static BigInteger demDuongDi(int N, int m) {
        if (N <= 0 || m <= 0) {
            return BigInteger.ZERO;
        }
        if (N == 1 || m == 1) {
            return BigInteger.ONE;
        }
        if (memo[N][m] == null) {
            memo[N][m] = demDuongDi(N - 1, m).add(demDuongDi(N, m - 1));
        }
        return memo[N][m];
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
