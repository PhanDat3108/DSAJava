// DSA07008 - BIẾN ĐỔI TRUNG TỐ - HẬU TỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07008%20-%20BI%E1%BA%BEN%20%C4%90%E1%BB%94I%20TRUNG%20T%E1%BB%90%20-%20H%E1%BA%ACU%20T%E1%BB%90.cpp
// Lũy thừa ^ kết hợp từ phải sang trái.

import java.util.Scanner;
import java.util.Stack;

public class DSA07008_BIEN_DOI_TRUNG_TO_HAU_TO {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        StringBuilder result = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    result.append(stack.pop());
                }
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else if (doUuTien(c) > 0) {
                while (!stack.isEmpty()
                        && stack.peek() != '('
                        && (doUuTien(stack.peek()) > doUuTien(c)
                                || (doUuTien(stack.peek()) == doUuTien(c) && c != '^'))) {
                    result.append(stack.pop());
                }
                stack.push(c);
            } else {
                result.append(c);
            }
        }
        while (!stack.isEmpty()) {
            char c = stack.pop();
            if (c != '(') {
                result.append(c);
            }
        }
        System.out.print(result);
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
