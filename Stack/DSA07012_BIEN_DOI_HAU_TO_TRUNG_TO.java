// DSA07012 - BIẾN ĐỔI HẬU TỐ - TRUNG TỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07012%20-%20BI%E1%BA%BEN%20%C4%90%E1%BB%94I%20H%E1%BA%ACU%20T%E1%BB%90%20-%20TRUNG%20T%E1%BB%90.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07012_BIEN_DOI_HAU_TO_TRUNG_TO {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        Stack<String> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ("+-*/^".indexOf(c) >= 0) {
                String right = stack.pop(), left = stack.pop();
                stack.push("(" + left + c + right + ")");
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
