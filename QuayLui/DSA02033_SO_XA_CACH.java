// DSA02033 - SỐ XA CÁCH
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02033%20-%20S%E1%BB%90%20XA%20C%C3%81CH.cpp

import java.util.Scanner;

public class DSA02033_SO_XA_CACH {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        backtrack(new int[N], new boolean[N + 1], 0);
    }

    public static void backtrack(int[] arr, boolean[] used, int index) {
        if (index == arr.length) {
            for (int v : arr) {
                System.out.print(v);
            }
            System.out.println();
            return;
        }
        for (int v = 1; v <= arr.length; v++) {
            if (!used[v] && (index == 0 || Math.abs(v - arr[index - 1]) != 1)) {
                used[v] = true;
                arr[index] = v;
                backtrack(arr, used, index + 1);
                used[v] = false;
            }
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
