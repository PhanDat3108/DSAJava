// DSA01021 - TỔ HỢP TIẾP THEO
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01021%20-%20T%E1%BB%94%20H%E1%BB%A2P%20TI%E1%BA%BEP%20THEO.cpp

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class DSA01021_TO_HOP_TIEP_THEO {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), K = sc.nextInt();
        int[] arr = new int[K];
        Set<Integer> old = new HashSet<>();
        for (int i = 0; i < K; i++) {
            arr[i] = sc.nextInt();
            old.add(arr[i]);
        }
        if (!sinhToHopKeTiep(arr, N)) {
            System.out.print(K);
            return;
        }
        int count = 0;
        for (int v : arr) {
            if (!old.contains(v)) {
                count++;
            }
        }
        System.out.print(count);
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
