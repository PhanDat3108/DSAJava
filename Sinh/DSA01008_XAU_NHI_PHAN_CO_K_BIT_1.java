// DSA01008 - XÂU NHỊ PHÂN CÓ K BIT 1
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01008%20-%20X%C3%82U%20NH%E1%BB%8A%20PH%C3%82N%20C%C3%93%20K%20BIT%201.cpp

import java.util.Scanner;

public class DSA01008_XAU_NHI_PHAN_CO_K_BIT_1 {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), K = sc.nextInt();
        sinh(new char[N], 0, K);
    }

    public static void sinh(char[] arr, int index, int left) {
        if (left < 0 || left > arr.length - index) {
            return;
        }
        if (index == arr.length) {
            System.out.println(new String(arr));
            return;
        }
        arr[index] = '0';
        sinh(arr, index + 1, left);
        arr[index] = '1';
        sinh(arr, index + 1, left - 1);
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
