// TH_NgoacVuongLonNhat - SỐ LƯỢNG DẤU NGOẶC VUÔNG LỚN NHẤT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/S%E1%BB%90%20L%C6%AF%E1%BB%A2NG%20D%E1%BA%A4U%20NGO%E1%BA%B6C%20VU%C3%94NG%20L%E1%BB%9AN%20NH%E1%BA%A4T.cpp

import java.util.Scanner;
import java.util.Stack;

public class TH_SO_LUONG_DAU_NGOAC_VUONG_LON_NHAT {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        int[] prefix = new int[s.length() + 1];
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int best = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            prefix[i + 1] = prefix[i] + (c == '[' ? 1 : 0);
            if ((c == ')' || c == ']')
                    && stack.peek() >= 0
                    && s.charAt(stack.peek()) == (c == ')' ? '(' : '[')) {
                stack.pop();
                best = Math.max(best, prefix[i + 1] - prefix[stack.peek() + 1]);
            } else {
                stack.push(i);
            }
        }
        System.out.println(best);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
