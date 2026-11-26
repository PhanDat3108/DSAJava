// DSA07013 - TÍNH GIÁ TRỊ BIỂU THỨC HẬU TỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07013%20-%20T%C3%8DNH%20GI%C3%81%20TR%E1%BB%8A%20BI%E1%BB%82U%20TH%E1%BB%A8C%20H%E1%BA%ACU%20T%E1%BB%90.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07013_TINH_GIA_TRI_BIEU_THUC_HAU_TO {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        Stack<Long> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ("+-*/".indexOf(c) >= 0) {
                long right = stack.pop(), left = stack.pop();
                stack.push(tinh(left, right, c));
            } else {
                stack.push((long) (c - '0'));
            }
        }
        System.out.print(stack.peek());
    }

    public static long tinh(long a, long b, char op) {
        switch (op) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                return a / b;
            default:
                throw new IllegalArgumentException("Toán tử không hợp lệ: " + op);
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
