// DSA02018 - BIỂU THỨC TOÁN HỌC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02018%20-%20BI%E1%BB%82U%20TH%E1%BB%A8C%20TO%C3%81N%20H%E1%BB%8CC.cpp

import java.util.Scanner;

public class DSA02018_BIEU_THUC_TOAN_HOC {
    public static int[] arr = new int[5];

    public static void xuLy(Scanner sc) {
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print(backtrack(0, 0) ? "YES" : "NO");
    }

    public static boolean backtrack(int mask, long value) {
        if (mask == 31) {
            return value == 23;
        }
        for (int i = 0; i < 5; i++) {
            if ((mask & (1 << i)) == 0) {
                int next = mask | (1 << i);
                if (mask == 0) {
                    if (backtrack(next, arr[i])) {
                        return true;
                    }
                } else if (backtrack(next, value + arr[i])
                        || backtrack(next, value - arr[i])
                        || backtrack(next, value * arr[i])) {
                    return true;
                }
            }
        }
        return false;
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
