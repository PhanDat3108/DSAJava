// DSA01007 - XÂU AB CÓ ĐỘ DÀI N
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01007%20-%20X%C3%82U%20AB%20C%C3%93%20%C4%90%E1%BB%98%20D%C3%80I%20N.cpp

import java.util.Scanner;

public class DSA01007_XAU_AB_CO_DO_DAI_N {

    public static void xuLy(Scanner sc) {
        sinh(new char[sc.nextInt()], 0);
    }

    public static void sinh(char[] arr, int index) {
        if (index == arr.length) {
            System.out.print(new String(arr) + " ");
            return;
        }
        for (char c = 'A'; c <= 'B'; c++) {
            arr[index] = c;
            sinh(arr, index + 1);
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
