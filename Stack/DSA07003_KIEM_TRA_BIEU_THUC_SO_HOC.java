// DSA07003 - KIỂM TRA BIỂU THỨC SỐ HỌC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07003%20-%20KI%E1%BB%82M%20TRA%20BI%E1%BB%82U%20TH%E1%BB%A8C%20S%E1%BB%90%20H%E1%BB%8CC.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07003_KIEM_TRA_BIEU_THUC_SO_HOC {

    public static void xuLy(Scanner sc) {
        String s = sc.nextLine();
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c != ')') {
                stack.push(c);
            } else {
                boolean operator = false;
                while (!stack.isEmpty()) {
                    char top = stack.pop();
                    if ("+-*/".indexOf(top) >= 0) {
                        operator = true;
                    }
                    if (top == '(') {
                        break;
                    }
                }
                if (!operator) {
                    System.out.print("Yes");
                    return;
                }
            }
        }
        System.out.print("No");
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
