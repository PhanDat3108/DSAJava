// TH_NhiPhanDoiXungChan - XÂU NHỊ PHÂN ĐỐI XỨNG ĐỘ DÀI CHẴN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/X%C3%82U%20NH%E1%BB%8A%20PH%C3%82N%20%C4%90%E1%BB%90I%20X%E1%BB%A8NG%20%C4%90%E1%BB%98%20D%C3%80I%20CH%E1%BA%B4N.cpp

import java.util.Scanner;

public class TH_XAU_NHI_PHAN_DOI_XUNG_DO_DAI_CHAN {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        for (int half = 1; half <= N / 2; half++) {
            sinh(new char[half], 0);
        }
    }

    public static void sinh(char[] arr, int index) {
        if (index == arr.length) {
            String s = new String(arr);
            System.out.print(s + new StringBuilder(s).reverse() + " ");
            return;
        }
        for (char c = '0'; c <= '1'; c++) {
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
