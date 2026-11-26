// DSA07004 - ĐẾM SỐ DẤU NGOẶC ĐỔI CHIỀU
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07004%20-%20%C4%90%E1%BA%BEM%20S%E1%BB%90%20D%E1%BA%A4U%20NGO%E1%BA%B6C%20%C4%90%E1%BB%94I%20CHI%E1%BB%80U.cpp

import java.util.Scanner;

public class DSA07004_DEM_SO_DAU_NGOAC_DOI_CHIEU {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        if (s.length() % 2 != 0) {
            System.out.print(-1);
            return;
        }
        int open = 0, close = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                open++;
            } else if (open > 0) {
                open--;
            } else {
                close++;
            }
        }
        System.out.print((open + 1) / 2 + (close + 1) / 2);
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
