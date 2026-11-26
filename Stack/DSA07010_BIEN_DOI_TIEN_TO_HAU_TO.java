// DSA07010 - BIẾN ĐỐI TIỀN TỐ - HẬU TỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07010%20-%20BI%E1%BA%BEN%20%C4%90%E1%BB%90I%20TI%E1%BB%80N%20T%E1%BB%90%20-%20H%E1%BA%ACU%20T%E1%BB%90.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07010_BIEN_DOI_TIEN_TO_HAU_TO {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        Stack<String> stack = new Stack<>();
        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);
            if ("+-*/^".indexOf(c) >= 0) {
                String left = stack.pop(), right = stack.pop();
                stack.push(left + right + c);
            } else {
                stack.push(String.valueOf(c));
            }
        }
        System.out.print(stack.peek());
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
