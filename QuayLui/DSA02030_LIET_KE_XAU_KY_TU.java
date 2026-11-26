// DSA02030 - LIỆT KÊ XÂU KÝ TỰ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02030%20-%20LI%E1%BB%86T%20K%C3%8A%20X%C3%82U%20K%C3%9D%20T%E1%BB%B0.cpp

import java.util.Scanner;

public class DSA02030_LIET_KE_XAU_KY_TU {

    public static void xuLy(Scanner sc) {
        char end = sc.next().charAt(0);
        int K = sc.nextInt();
        backtrack(new char[K], 0, 'A', end);
    }

    public static void backtrack(char[] arr, int index, char first, char last) {
        if (index == arr.length) {
            System.out.println(new String(arr));
            return;
        }
        for (char c = first; c <= last; c++) {
            arr[index] = c;
            backtrack(arr, index + 1, c, last);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
