// DSA02011 - MÁY ATM
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02011%20-%20M%C3%81Y%20ATM.cpp

import java.util.Arrays;
import java.util.Scanner;

public class DSA02011_MAY_ATM {
    public static int[] arr;
    public static long[] suffix;
    public static long target;
    public static int best;

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        target = sc.nextLong();
        arr = new int[N];
        best = N + 1;
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        suffix = new long[N + 1];
        for (int i = N - 1; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + arr[N - 1 - i];
        }
        backtrack(0, 0, 0);
        System.out.print(best > N ? -1 : best);
    }

    public static void backtrack(int index, long sum, int count) {
        if (sum == target) {
            best = Math.min(best, count);
            return;
        }
        if (index == arr.length || sum > target || count >= best || sum + suffix[index] < target) {
            return;
        }
        backtrack(index + 1, sum + arr[arr.length - 1 - index], count + 1);
        backtrack(index + 1, sum, count);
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
