// TH_CauDungQuyTac - KIỂM TRA CÂU VIẾT ĐÚNG QUY TẮC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/KI%E1%BB%82M%20TRA%20C%C3%82U%20VI%E1%BA%BET%20%C4%90%C3%9ANG%20QUY%20T%E1%BA%AEC.cpp

import java.util.Scanner;
import java.util.Stack;

public class TH_KIEM_TRA_CAU_VIET_DUNG_QUY_TAC {

    public static void xuLy(Scanner sc) {
        String s = sc.nextLine();
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[') {
                stack.push(c);
            } else if (c == ')' || c == ']') {
                if (stack.isEmpty() || stack.pop() != (c == ')' ? '(' : '[')) {
                    System.out.print("NO");
                    return;
                }
            }
        }
        System.out.print(stack.isEmpty() ? "YES" : "NO");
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
