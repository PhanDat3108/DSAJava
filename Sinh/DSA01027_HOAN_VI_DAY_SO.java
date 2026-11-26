// DSA01027 - HOÁN VỊ DÃY SỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01027%20-%20HO%C3%81N%20V%E1%BB%8A%20D%C3%83Y%20S%E1%BB%90.cpp

import java.util.Arrays;
import java.util.Scanner;

public class DSA01027_HOAN_VI_DAY_SO {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        do {
            for (int v : arr) {
                System.out.print(v + " ");
            }
            System.out.println();
        } while (sinhHoanViKeTiep(arr));
    }

    public static boolean sinhHoanViKeTiep(int[] arr) {
        int i = arr.length - 2;
        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }
        if (i < 0) {
            daoNguoc(arr, 0, arr.length - 1);
            return false;
        }
        int j = arr.length - 1;
        while (arr[j] <= arr[i]) {
            j--;
        }
        int fix = arr[i];
        arr[i] = arr[j];
        arr[j] = fix;
        daoNguoc(arr, i + 1, arr.length - 1);
        return true;
    }

    public static void daoNguoc(int[] arr, int l, int r) {
        while (l < r) {
            int fix = arr[l];
            arr[l++] = arr[r];
            arr[r--] = fix;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
