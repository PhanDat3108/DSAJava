// DSA01004 - SINH TỔ HỢP
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01004%20-%20SINH%20T%E1%BB%94%20H%E1%BB%A2P.cpp

import java.util.Scanner;

public class DSA01004_SINH_TO_HOP {
    public static void sinh(int N, int K) {
        int[] arr = new int[K];
        for (int m = 0; m < K; m++) {
            arr[m] = m + 1;
        }
        while (true) {
            for (int x : arr) {
                System.out.print(x);
            }
            System.out.print(" ");

            int index = K - 1;
            while (index >= 0 && arr[index] == N - K + index + 1) {
                index--;
            }
            if (index < 0) {
                return;
            }
            arr[index]++;
            for (int k = index + 1; k < K; k++) {
                arr[k] = arr[k - 1] + 1;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T > 0) {
            T--;
            int N = sc.nextInt();
            int K = sc.nextInt();
            sinh(N, K);
            System.out.println();
        }
    }
}
