// DSA01022 - SỐ THỨ TỰ HOÁN VỊ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01022%20-%20S%E1%BB%90%20TH%E1%BB%A8%20T%E1%BB%B0%20HO%C3%81N%20V%E1%BB%8A.cpp
// Tính hạng trực tiếp để tránh lỗi dừng sinh của bản C++.

import java.math.BigInteger;
import java.util.Scanner;

public class DSA01022_SO_THU_TU_HOAN_VI {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        BigInteger[] factorial = new BigInteger[N + 1];
        factorial[0] = BigInteger.ONE;
        for (int i = 1; i <= N; i++) {
            factorial[i] = factorial[i - 1].multiply(BigInteger.valueOf(i));
        }
        boolean[] used = new boolean[N + 1];
        BigInteger rank = BigInteger.ONE;
        for (int i = 0; i < N; i++) {
            int v = sc.nextInt(), less = 0;
            for (int j = 1; j < v; j++) {
                if (!used[j]) {
                    less++;
                }
            }
            rank = rank.add(factorial[N - i - 1].multiply(BigInteger.valueOf(less)));
            used[v] = true;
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
