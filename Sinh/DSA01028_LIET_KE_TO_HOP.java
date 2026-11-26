// DSA01028 - LIỆT KÊ TỔ HỢP
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01028%20-%20LI%E1%BB%86T%20K%C3%8A%20T%E1%BB%94%20H%E1%BB%A2P.cpp

import java.util.Scanner;
import java.util.TreeSet;

public class DSA01028_LIET_KE_TO_HOP {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), K = sc.nextInt();
        TreeSet<Integer> set = new TreeSet<>();
        for (int i = 0; i < N; i++) {
            set.add(sc.nextInt());
        }
        Integer[] values = set.toArray(new Integer[0]);
        if (K > values.length) {
            return;
        }
        int[] arr = new int[K];
        for (int i = 0; i < K; i++) {
            arr[i] = i + 1;
        }
        do {
            for (int v : arr) {
                System.out.print(values[v - 1] + " ");
            }
            System.out.println();
        } while (sinhToHopKeTiep(arr, values.length));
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
        xuLy(sc);
    }
}
