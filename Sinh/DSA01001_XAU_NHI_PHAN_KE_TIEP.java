// DSA01001 - XÂU NHỊ PHÂN KẾ TIẾP
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01001%20-%20X%C3%82U%20NH%E1%BB%8A%20PH%C3%82N%20K%E1%BA%BE%20TI%E1%BA%BEP.cpp

import java.util.Scanner;

public class DSA01001_XAU_NHI_PHAN_KE_TIEP {

    public static void xuLy(Scanner sc) {
        char[] arr = sc.next().toCharArray();
        int i = arr.length - 1;
        while (i >= 0 && arr[i] == '1') {
            arr[i--] = '0';
        }
        if (i >= 0) {
            arr[i] = '1';
        }
        System.out.print(new String(arr));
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
