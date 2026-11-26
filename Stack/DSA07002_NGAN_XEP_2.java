// DSA07002 - NGĂN XẾP 2
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07002%20-%20NG%C4%82N%20X%E1%BA%BEP%202.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07002_NGAN_XEP_2 {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        Stack<Integer> stack = new Stack<>();
        while (N-- > 0) {
            String command = sc.next();
            if (command.equals("PUSH")) {
                stack.push(sc.nextInt());
            } else if (command.equals("POP")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else if (command.equals("PRINT")) {
                System.out.println(stack.isEmpty() ? "NONE" : stack.peek());
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
