// DSA02035 - HOÁN VỊ CÁC CHỮ SỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02035%20-%20HO%C3%81N%20V%E1%BB%8A%20C%C3%81C%20CH%E1%BB%AE%20S%E1%BB%90.cpp

import java.util.Scanner;

public class DSA02035_HOAN_VI_CAC_CHU_SO {
    public static String[] values;
    public static long best;

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), K = sc.nextInt();
        values = new String[N];
        for (int i = 0; i < N; i++) {
            values[i] = sc.next();
        }
        best = Long.MAX_VALUE;
        backtrack(new int[K], new boolean[K], 0);
        System.out.print(best);
    }

    public static void backtrack(int[] order, boolean[] used, int index) {
        if (index == order.length) {
            long low = Long.MAX_VALUE, high = Long.MIN_VALUE;
            for (String s : values) {
                long value = 0;
                for (int i : order) {
                    value = value * 10 + s.charAt(i) - '0';
                }
                low = Math.min(low, value);
                high = Math.max(high, value);
            }
            best = Math.min(best, high - low);
            return;
        }
        for (int i = 0; i < order.length; i++) {
            if (!used[i]) {
                used[i] = true;
                order[index] = i;
                backtrack(order, used, index + 1);
                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
