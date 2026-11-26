// DSA02028 - CHIA ĐỀU
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02028%20-%20CHIA%20%C4%90%E1%BB%80U.cpp

import java.util.Scanner;

public class DSA02028_CHIA_DEU {
    public static int N;
    public static long[] prefix;
    public static long target;

    public static void xuLy(Scanner sc) {
        N = sc.nextInt();
        int K = sc.nextInt();
        prefix = new long[N + 1];
        for (int i = 1; i <= N; i++) {
            prefix[i] = prefix[i - 1] + sc.nextLong();
        }
        if (K <= 0 || K > N || prefix[N] % K != 0) {
            System.out.print(0);
            return;
        }
        target = prefix[N] / K;
        System.out.print(backtrack(0, K));
    }

    public static long backtrack(int start, int groups) {
        if (groups == 1) {
            return start < N && prefix[N] - prefix[start] == target ? 1 : 0;
        }
        long count = 0;
        for (int end = start + 1; end <= N - groups + 1; end++) {
            if (prefix[end] - prefix[start] == target) {
                count += backtrack(end, groups - 1);
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
