// TH_DaoTu - ĐẢO TỪ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/%C4%90%E1%BA%A2O%20T%E1%BB%AA.cpp

import java.util.Scanner;
import java.util.Stack;
import java.util.StringTokenizer;

public class TH_DAO_TU {

    public static void xuLy(Scanner sc) {
        StringTokenizer tokens = new StringTokenizer(sc.nextLine());
        while (tokens.hasMoreTokens()) {
            Stack<Character> stack = new Stack<>();
            for (char c : tokens.nextToken().toCharArray()) {
                stack.push(c);
            }
            while (!stack.isEmpty()) {
                System.out.print(stack.pop());
            }
            System.out.print(" ");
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
