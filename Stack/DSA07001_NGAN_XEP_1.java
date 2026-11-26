// DSA07001 - NGĂN XẾP 1
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07001%20-%20NG%C4%82N%20X%E1%BA%BEP%201.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07001_NGAN_XEP_1 {

    public static void xuLy(Scanner sc) {
        Stack<Integer> stack = new Stack<>();
        String command;
        while (sc.hasNext()) {
            command = sc.next();
            if (command.equals("push")) {
                stack.push(sc.nextInt());
            } else if (command.equals("pop")) {
                if (!stack.isEmpty()) {
                    stack.pop();
                }
            } else if (command.equals("show")) {
                if (stack.isEmpty()) {
                    System.out.print("empty");
                } else {
                    for (int v : stack) {
                        System.out.print(v + " ");
                    }
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
