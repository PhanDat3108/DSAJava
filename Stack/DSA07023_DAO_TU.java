// DSA07023 - ĐẢO TỪ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07023%20-%20%C4%90%E1%BA%A2O%20T%E1%BB%AA.cpp

import java.util.Scanner;
import java.util.Stack;
import java.util.StringTokenizer;

public class DSA07023_DAO_TU {

    public static void xuLy(Scanner sc) {
        String s = sc.nextLine();
        Stack<String> stack = new Stack<>();
        StringTokenizer tokens = new StringTokenizer(s);
        while (tokens.hasMoreTokens()) {
            stack.push(tokens.nextToken());
        }
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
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
