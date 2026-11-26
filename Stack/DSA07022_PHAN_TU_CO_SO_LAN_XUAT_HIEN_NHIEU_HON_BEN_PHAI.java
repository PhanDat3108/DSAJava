// DSA07022 - PHẦN TỬ CÓ SỐ LẦN XUẤT HIỆN NHIỀU HƠN BÊN PHẢI
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07022%20-%20PH%E1%BA%A6N%20T%E1%BB%AC%20C%C3%93%20S%E1%BB%90%20L%E1%BA%A6N%20XU%E1%BA%A4T%20HI%E1%BB%86N%20NHI%E1%BB%80U%20H%C6%A0N%20B%C3%8AN%20PH%E1%BA%A2I.cpp

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;

public class DSA07022_PHAN_TU_CO_SO_LAN_XUAT_HIEN_NHIEU_HON_BEN_PHAI {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        int[] arr = new int[N], result = new int[N];
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
            if (!frequency.containsKey(arr[i])) {
                frequency.put(arr[i], 0);
            }
            frequency.put(arr[i], frequency.get(arr[i]) + 1);
        }
        Stack<Integer> stack = new Stack<>();
        for (int i = N - 1; i >= 0; i--) {
            while (!stack.isEmpty() && frequency.get(stack.peek()) <= frequency.get(arr[i])) {
                stack.pop();
            }
            result[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(arr[i]);
        }
        for (int v : result) {
            System.out.print(v + " ");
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
