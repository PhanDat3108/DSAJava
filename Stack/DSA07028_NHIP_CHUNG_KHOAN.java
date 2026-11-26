// DSA07028 - NHỊP CHỨNG KHOÁN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07028%20-%20NH%E1%BB%8AP%20CH%E1%BB%A8NG%20KHO%C3%81N.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07028_NHIP_CHUNG_KHOAN {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        int[] arr = new int[N];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
            while (!stack.isEmpty() && arr[stack.peek()] <= arr[i]) {
                stack.pop();
            }
            System.out.print((stack.isEmpty() ? i + 1 : i - stack.peek()) + " ");
            stack.push(i);
        }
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
