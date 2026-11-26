// DSA02021 - KÝ TỰ ĐẶC BIỆT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02021%20-%20K%C3%9D%20T%E1%BB%B0%20%C4%90%E1%BA%B6C%20BI%E1%BB%86T.cpp
// Truy ngược phép nhân đôi và xoay ký tự cuối; tránh chỉ số chưa khởi tạo trong C++.

import java.util.Scanner;

public class DSA02021_KY_TU_DAC_BIET {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        long position = sc.nextLong();
        while (position > s.length()) {
            long half = s.length();
            while (half <= (position - 1) / 2) {
                half *= 2;
            }
            position = position == half + 1 ? half : position - half - 1;
        }
        System.out.print(s.charAt((int) position - 1));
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
