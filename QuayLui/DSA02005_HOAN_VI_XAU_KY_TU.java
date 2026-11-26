// DSA02005 - HOÁN VỊ XÂU KÝ TỰ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02005%20-%20HO%C3%81N%20V%E1%BB%8A%20X%C3%82U%20K%C3%9D%20T%E1%BB%B0.cpp

import java.util.Arrays;
import java.util.Scanner;

public class DSA02005_HOAN_VI_XAU_KY_TU {
    public static int N;
    public static char[] arr;
    public static char[] sb;
    public static boolean[] used;

    public static void backtrack(int index) {
        if (index == N) {
            for (char x : sb) {
                System.out.print(x);
            }
            System.out.print(" ");
            return;
        }
        for (int k = 0; k < N; k++) {
            if (!used[k]) {
                sb[index] = arr[k];
                used[k] = true;
                backtrack(index + 1);
                used[k] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T > 0) {
            T--;
            arr = sc.next().toCharArray();
            Arrays.sort(arr);
            N = arr.length;
            sb = new char[N];
            used = new boolean[N];
            backtrack(0);
            System.out.println();
        }
    }
}
