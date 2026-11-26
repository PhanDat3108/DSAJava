// TH_BieuThucDung - BIỂU THỨC ĐÚNG
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/BI%E1%BB%82U%20TH%E1%BB%A8C%20%C4%90%C3%9ANG.cpp

import java.util.Scanner;

public class TH_BIEU_THUC_DUNG {

    public static void xuLy(Scanner sc) {
        String s = sc.nextLine();
        int balance = 0, best = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                best = Math.max(best, ++balance);
            } else if (c == ')' && --balance < 0) {
                System.out.print(-1);
                return;
            }
        }
        System.out.print(balance == 0 ? best : -1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        sc.nextLine();
        while (T > 0) {
            T--;
            xuLy(sc);
            System.out.println();
        }
    }
}
