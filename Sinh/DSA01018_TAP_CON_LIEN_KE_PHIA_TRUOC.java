// DSA01018 - TẬP CON LIỀN KỀ PHÍA TRƯỚC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01018%20-%20T%E1%BA%ACP%20CON%20LI%E1%BB%80N%20K%E1%BB%80%20PH%C3%8DA%20TR%C6%AF%E1%BB%9AC.cpp

import java.util.Scanner;

public class DSA01018_TAP_CON_LIEN_KE_PHIA_TRUOC {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), K = sc.nextInt();
        int[] arr = new int[K];
        for (int j = 0; j < K; j++) {
            arr[j] = sc.nextInt();
        }
        int i = K - 1;
        while (i >= 0 && arr[i] == (i == 0 ? 1 : arr[i - 1] + 1)) {
            i--;
        }
        if (i >= 0) {
            arr[i]--;
        }
        for (int j = i + 1; j < K; j++) {
            arr[j] = N - K + j + 1;
        }
        for (int v : arr) {
            System.out.print(v + " ");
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
