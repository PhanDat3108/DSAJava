// DSA07029 - GIẢI MÃ XÂU KÝ TỰ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07029%20-%20GI%E1%BA%A2I%20M%C3%83%20X%C3%82U%20K%C3%9D%20T%E1%BB%B0.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07029_GIAI_MA_XAU_KY_TU {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        Stack<StringBuilder> strings = new Stack<>();
        Stack<Integer> counts = new Stack<>();
        StringBuilder current = new StringBuilder();
        int number = 0;
        boolean hasNumber = false;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                number = number * 10 + c - '0';
                hasNumber = true;
            } else if (c == '[') {
                strings.push(current);
                counts.push(hasNumber ? number : 1);
                current = new StringBuilder();
                number = 0;
                hasNumber = false;
            } else if (c == ']') {
                StringBuilder prefix = strings.pop();
                int times = counts.pop();
                for (int i = 0; i < times; i++) {
                    prefix.append(current);
                }
                current = prefix;
            } else {
                current.append(c);
            }
        }
        System.out.print(current);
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
