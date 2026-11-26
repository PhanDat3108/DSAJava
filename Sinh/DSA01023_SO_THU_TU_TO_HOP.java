// DSA01023 - SỐ THỨ TỰ TỔ HỢP
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01023%20-%20S%E1%BB%90%20TH%E1%BB%A8%20T%E1%BB%B0%20T%E1%BB%94%20H%E1%BB%A2P.cpp

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;

public class DSA01023_SO_THU_TU_TO_HOP {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), K = sc.nextInt(), previous = 0;
        BigInteger[][] c = new BigInteger[N + 1][N + 1];
        for (int i = 0; i <= N; i++) {
            Arrays.fill(c[i], BigInteger.ZERO);
            c[i][0] = BigInteger.ONE;
            for (int j = 1; j <= i; j++) {
                c[i][j] = c[i - 1][j - 1].add(c[i - 1][j]);
            }
        }
        BigInteger rank = BigInteger.ONE;
        for (int i = 0; i < K; i++) {
            int v = sc.nextInt();
            for (int j = previous + 1; j < v; j++) {
                rank = rank.add(c[N - j][K - i - 1]);
            }
            previous = v;
        }
        System.out.print(rank);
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
