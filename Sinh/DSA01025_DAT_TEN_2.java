// DSA01025 - ĐẶT TÊN - 2
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01025%20-%20%C4%90%E1%BA%B6T%20T%C3%8AN%20-%202.cpp

import java.util.Scanner;

public class DSA01025_DAT_TEN_2 {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), K = sc.nextInt();
        if (K > N) {
            return;
        }
        int[] arr = new int[K];
        for (int i = 0; i < K; i++) {
            arr[i] = i + 1;
        }
        do {
            for (int v : arr) {
                System.out.print((char) ('A' + v - 1));
            }
            System.out.println();
        } while (sinhToHopKeTiep(arr, N));
    }

    public static boolean sinhToHopKeTiep(int[] arr, int N) {
        int K = arr.length, i = K - 1;
        while (i >= 0 && arr[i] == N - K + i + 1) {
            i--;
        }
        if (i < 0) {
            for (int j = 0; j < K; j++) {
                arr[j] = j + 1;
            }
            return false;
        }
        arr[i]++;
        for (int j = i + 1; j < K; j++) {
            arr[j] = arr[j - 1] + 1;
        }
        return true;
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
