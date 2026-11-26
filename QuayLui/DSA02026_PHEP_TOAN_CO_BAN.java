// DSA02026 - PHÉP TOÁN CƠ BẢN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02026%20-%20PH%C3%89P%20TO%C3%81N%20C%C6%A0%20B%E1%BA%A2N.cpp

import java.util.Scanner;

public class DSA02026_PHEP_TOAN_CO_BAN {

    public static void xuLy(Scanner sc) {
        String left = sc.next(), op = sc.next(), right = sc.next();
        sc.next();
        String result = sc.next();
        for (int x = 10; x <= 99; x++) {
            if (kiemTra(left, x)) {
                for (char sign : new char[] {'+', '-'}) {
                    if (op.equals("?") || op.charAt(0) == sign) {
                        for (int y = 10; y <= 99; y++) {
                            if (kiemTra(right, y)) {
                                int z = sign == '+' ? x + y : x - y;
                                if (z >= 10 && z <= 99 && kiemTra(result, z)) {
                                    System.out.print(x + " " + sign + " " + y + " = " + z);
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        System.out.print("WRONG PROBLEM!");
    }

    public static boolean kiemTra(String pattern, int number) {
        String s = Integer.toString(number);
        for (int i = 0; i < 2; i++) {
            if (pattern.charAt(i) != '?' && pattern.charAt(i) != s.charAt(i)) {
                return false;
            }
        }
        return true;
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
