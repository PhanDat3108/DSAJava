// DSA07007 - SO SÁNH BIỂU THỨC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07007%20-%20SO%20S%C3%81NH%20BI%E1%BB%82U%20TH%E1%BB%A8C.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07007_SO_SANH_BIEU_THUC {

    public static void xuLy(Scanner sc) {
        System.out.print(boNgoac(sc.next()).equals(boNgoac(sc.next())) ? "YES" : "NO");
    }

    public static String boNgoac(String s) {
        Stack<Integer> signs = new Stack<>();
        signs.push(1);
        int sign = 1;
        StringBuilder result = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == '+') {
                sign = 1;
            } else if (c == '-') {
                sign = -1;
            } else if (c == '(') {
                signs.push(signs.peek() * sign);
                sign = 1;
            } else if (c == ')') {
                signs.pop();
            } else if (!Character.isWhitespace(c)) {
                int effective = signs.peek() * sign;
                if (effective < 0) {
                    result.append('-');
                } else if (result.length() > 0) {
                    result.append('+');
                }
                result.append(c);
                sign = 1;
            }
        }
        return result.toString();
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
