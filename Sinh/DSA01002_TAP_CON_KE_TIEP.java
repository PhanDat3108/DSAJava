// DSA01002 - TẬP CON KẾ TIẾP
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01002%20-%20T%E1%BA%ACP%20CON%20K%E1%BA%BE%20TI%E1%BA%BEP.cpp

import java.util.Scanner;

public class DSA01002_TAP_CON_KE_TIEP {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), K = sc.nextInt();
        int[] arr = new int[K];
        for (int i = 0; i < K; i++) {
            arr[i] = sc.nextInt();
        }
        sinhToHopKeTiep(arr, N);
        for (int v : arr) {
            System.out.print(v + " ");
        }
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
