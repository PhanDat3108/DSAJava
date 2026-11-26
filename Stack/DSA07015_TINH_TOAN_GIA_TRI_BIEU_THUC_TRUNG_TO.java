// DSA07015 - TÍNH TOÁN GIÁ TRỊ BIỂU THỨC TRUNG TỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07015%20-%20T%C3%8DNH%20TO%C3%81N%20GI%C3%81%20TR%E1%BB%8A%20BI%E1%BB%82U%20TH%E1%BB%A8C%20TRUNG%20T%E1%BB%90.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07015_TINH_TOAN_GIA_TRI_BIEU_THUC_TRUNG_TO {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        Stack<Long> numbers = new Stack<>();
        Stack<Character> operators = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                long value = 0;
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    value = value * 10 + s.charAt(i++) - '0';
                }
                i--;
                numbers.push(value);
            } else if (c == '(') {
                operators.push(c);
            } else if (c == ')') {
                while (operators.peek() != '(') {
                    apply(numbers, operators.pop());
                }
                operators.pop();
            } else {
                while (!operators.isEmpty()
                        && operators.peek() != '('
                        && doUuTien(operators.peek()) >= doUuTien(c)) {
                    apply(numbers, operators.pop());
                }
                operators.push(c);
            }
        }
        while (!operators.isEmpty()) {
            apply(numbers, operators.pop());
        }
        System.out.print(numbers.peek());
    }

    public static int doUuTien(char c) {
        if (c == '^') {
            return 3;
        }
        if (c == '*' || c == '/') {
            return 2;
        }
        if (c == '+' || c == '-') {
            return 1;
        }
        return 0;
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

    public static void apply(Stack<Long> numbers, char op) {
        long right = numbers.pop(), left = numbers.pop();
        numbers.push(tinh(left, right, op));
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
