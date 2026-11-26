// DSA01011 - HOÁN VỊ TIẾP THEO CỦA CHUỖI SỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01011%20-%20HO%C3%81N%20V%E1%BB%8A%20TI%E1%BA%BEP%20THEO%20C%E1%BB%A6A%20CHU%E1%BB%96I%20S%E1%BB%90.cpp

import java.util.Scanner;

public class DSA01011_HOAN_VI_TIEP_THEO_CUA_CHUOI_SO {

    public static void xuLy(Scanner sc) {
        String id = sc.next(), s = sc.next();
        int[] arr = new int[s.length()];
        for (int k = 0; k < s.length(); k++) {
            arr[k] = s.charAt(k);
        }
        System.out.print(id + " ");
        if (!sinhHoanViKeTiep(arr)) {
            System.out.print("BIGGEST");
        } else {
            for (int v : arr) {
                System.out.print((char) v);
            }
        }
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
