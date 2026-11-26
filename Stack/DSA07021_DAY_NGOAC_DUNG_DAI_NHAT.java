// DSA07021 - DÃY NGOẶC ĐÚNG DÀI NHẤT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07021%20-%20D%C3%83Y%20NGO%E1%BA%B6C%20%C4%90%C3%9ANG%20D%C3%80I%20NH%E1%BA%A4T.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07021_DAY_NGOAC_DUNG_DAI_NHAT {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    best = Math.max(best, i - stack.peek());
                }
            }
        }
        System.out.print(best);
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
