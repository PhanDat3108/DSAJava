// DSA07016 - BIỂU THỨC TĂNG GIẢM
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07016%20-%20BI%E1%BB%82U%20TH%E1%BB%A8C%20T%C4%82NG%20GI%E1%BA%A2M.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07016_BIEU_THUC_TANG_GIAM {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i <= s.length(); i++) {
            stack.push(i + 1);
            if (i == s.length() || s.charAt(i) == 'I') {
                while (!stack.isEmpty()) {
                    System.out.print(stack.pop());
                }
            }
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
