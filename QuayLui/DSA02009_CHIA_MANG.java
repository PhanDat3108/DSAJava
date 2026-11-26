// DSA02009 - CHIA MẢNG
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02009%20-%20CHIA%20M%E1%BA%A2NG.cpp
// Mỗi phần tử chỉ được dùng một lần; cắt các nhánh có nhóm tương đương.

import java.util.Arrays;
import java.util.Scanner;

public class DSA02009_CHIA_MANG {
    public static int[] arr;
    public static long target;

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), K = sc.nextInt();
        arr = new int[N];
        long sum = 0;
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        if (K <= 0 || K > N || sum % K != 0) {
            System.out.print(0);
            return;
        }
        Arrays.sort(arr);
        for (int l = 0, r = N - 1; l < r; l++, r--) {
            int fix = arr[l];
            arr[l] = arr[r];
            arr[r] = fix;
        }
        target = sum / K;
        if (arr[0] > target) {
            System.out.print(0);
            return;
        }
        System.out.print(backtrack(0, new long[K], new int[K]) ? 1 : 0);
    }

    public static boolean backtrack(int index, long[] sums, int[] sizes) {
        if (index == arr.length) {
            for (int i = 0; i < sums.length; i++) {
                if (sums[i] != target || sizes[i] == 0) {
                    return false;
                }
            }
            return true;
        }
        for (int i = 0; i < sums.length; i++) {
            boolean equivalent = false;
            for (int j = 0; j < i; j++) {
                if (sums[j] == sums[i] && (sizes[j] == 0) == (sizes[i] == 0)) {
                    equivalent = true;
                }
            }
            if (equivalent || sums[i] + arr[index] > target) {
                continue;
            }
            sums[i] += arr[index];
            sizes[i]++;
            if (backtrack(index + 1, sums, sizes)) {
                return true;
            }
            sums[i] -= arr[index];
            sizes[i]--;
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
