// DSA07041 - BIỂU THỨC ĐÚNG DÀI NHẤT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07041%20-%20BI%E1%BB%82U%20TH%E1%BB%A8C%20%C4%90%C3%9ANG%20D%C3%80I%20NH%E1%BA%A4T.cpp
// Đếm dãy con ngoặc đúng không bắt buộc liên tiếp, khác DSA07021.

import java.util.Scanner;

public class DSA07041_BIEU_THUC_DUNG_DAI_NHAT {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        int open = 0, pairs = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                open++;
            } else if (open > 0) {
                open--;
                pairs++;
            }
        }
        System.out.print(2 * pairs);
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
