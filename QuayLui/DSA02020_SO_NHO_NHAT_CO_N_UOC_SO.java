// DSA02020 - SỐ NHỎ NHẤT CÓ N ƯỚC SỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02020%20-%20S%E1%BB%90%20NH%E1%BB%8E%20NH%E1%BA%A4T%20C%C3%93%20N%20%C6%AF%E1%BB%9AC%20S%E1%BB%90.cpp
// Quay lui các số mũ không tăng; BigInteger tránh tràn số khi nhân.

import java.math.BigInteger;
import java.util.Scanner;

public class DSA02020_SO_NHO_NHAT_CO_N_UOC_SO {
    public static BigInteger best;

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        best = BigInteger.ONE.shiftLeft(N - 1);
        backtrack(0, N - 1, N, BigInteger.ONE);
        System.out.print(best);
    }

    public static final int[] PRIMES = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47};

    public static void backtrack(int index, int maxExponent, int remaining, BigInteger value) {
        if (remaining == 1) {
            if (value.compareTo(best) < 0) {
                best = value;
            }
            return;
        }
        if (index == PRIMES.length) {
            return;
        }
        BigInteger power = value;
        for (int exponent = 1; exponent <= maxExponent && exponent < remaining; exponent++) {
            power = power.multiply(BigInteger.valueOf(PRIMES[index]));
            if (power.compareTo(best) >= 0) {
                break;
            }
            if (remaining % (exponent + 1) == 0) {
                backtrack(index + 1, exponent, remaining / (exponent + 1), power);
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
