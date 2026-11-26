// DSA07045 - GÕ BÀN PHÍM
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07045%20-%20G%C3%95%20B%C3%80N%20PH%C3%8DM.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07045_GO_BAN_PHIM {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        StringBuilder left = new StringBuilder();
        Stack<Character> right = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '<') {
                if (left.length() > 0) {
                    right.push(left.charAt(left.length() - 1));
                    left.setLength(left.length() - 1);
                }
            } else if (c == '>') {
                if (!right.isEmpty()) {
                    left.append(right.pop());
                }
            } else if (c == '-') {
                if (left.length() > 0) {
                    left.setLength(left.length() - 1);
                }
            } else {
                left.append(c);
            }
        }
        while (!right.isEmpty()) {
            left.append(right.pop());
        }
        System.out.println(left);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
