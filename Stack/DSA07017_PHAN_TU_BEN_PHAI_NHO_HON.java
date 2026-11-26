// DSA07017 - PHẦN TỬ BÊN PHẢI NHỎ HƠN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07017%20-%20PH%E1%BA%A6N%20T%E1%BB%AC%20B%C3%8AN%20PH%E1%BA%A2I%20NH%E1%BB%8E%20H%C6%A0N.cpp

import java.util.Scanner;
import java.util.Stack;

public class DSA07017_PHAN_TU_BEN_PHAI_NHO_HON {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        int[] arr = new int[N], greater = new int[N], smaller = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        Stack<Integer> stack = new Stack<>();
        for (int i = N - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] <= arr[i]) {
                stack.pop();
            }
            greater[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        stack.clear();
        for (int i = N - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() >= arr[i]) {
                stack.pop();
            }
            smaller[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(arr[i]);
        }
        for (int i = 0; i < N; i++) {
            System.out.print((greater[i] < 0 ? -1 : smaller[greater[i]]) + " ");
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
