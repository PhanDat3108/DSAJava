// DSA02038 - DÃY CON CÓ K PHẦN TỬ TĂNG DẦN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02038%20-%20D%C3%83Y%20CON%20C%C3%93%20K%20PH%E1%BA%A6N%20T%E1%BB%AC%20T%C4%82NG%20D%E1%BA%A6N.cpp

import java.util.Arrays;
import java.util.Scanner;

public class DSA02038_DAY_CON_CO_K_PHAN_TU_TANG_DAN {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), K = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        backtrack(arr, new int[K], 0, 0);
    }

    public static void backtrack(int[] arr, int[] path, int index, int start) {
        if (index == path.length) {
            for (int v : path) {
                System.out.print(v + " ");
            }
            System.out.println();
            return;
        }
        for (int i = start; i <= arr.length - (path.length - index); i++) {
            path[index] = arr[i];
            backtrack(arr, path, index + 1, i + 1);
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
