// TH_HoanViNguoc - HOÁN VỊ NGƯỢC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/HO%C3%81N%20V%E1%BB%8A%20NG%C6%AF%E1%BB%A2C.cpp

import java.util.Scanner;

public class TH_HOAN_VI_NGUOC {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = i + 1;
        }
        boolean first = true;
        do {
            if (!first) {
                System.out.print(",");
            }
            first = false;
            for (int v : arr) {
                System.out.print(N + 1 - v);
            }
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
        int T = sc.nextInt();
        while (T > 0) {
            T--;
            xuLy(sc);
            System.out.println();
        }
    }
}
