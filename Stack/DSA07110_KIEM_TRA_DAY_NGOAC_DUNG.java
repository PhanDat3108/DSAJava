// DSA07110 - KIỂM TRA DÃY NGOẶC ĐÚNG
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07110%20-%20KI%E1%BB%82M%20TRA%20D%C3%83Y%20NGO%E1%BA%B6C%20%C4%90%C3%9ANG.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07110_KIEM_TRA_DAY_NGOAC_DUNG {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if ("([{ ".indexOf(c) >= 0) {
                stack.push(c);
            } else {
                int index = ")]}".indexOf(c);
                if (index < 0 || stack.isEmpty() || stack.pop() != "([{ ".charAt(index)) {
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
        while (T > 0) {
            T--;
            xuLy(sc);
            System.out.println();
        }
    }
}
