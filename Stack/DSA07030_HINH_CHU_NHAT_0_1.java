// DSA07030 - HÌNH CHỮ NHẬT 0-1
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07030%20-%20H%C3%8CNH%20CH%E1%BB%AE%20NH%E1%BA%ACT%200-1.cpp

import java.util.Scanner;

public class DSA07030_HINH_CHU_NHAT_0_1 {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), m = sc.nextInt();
        int[] heights = new int[m];
        long best = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < m; j++) {
                heights[j] = sc.nextInt() == 0 ? 0 : heights[j] + 1;
            }
            best = Math.max(best, hinhChuNhat(heights));
        }
        System.out.print(best);
    }

    public static long hinhChuNhat(int[] heights) {
        int[] stack = new int[heights.length + 1];
        int size = 0;
        long best = 0;
        for (int i = 0; i <= heights.length; i++) {
            int current = i == heights.length ? 0 : heights[i];
            while (size > 0 && heights[stack[size - 1]] >= current) {
                int h = heights[stack[--size]];
                int width = size == 0 ? i : i - stack[size - 1] - 1;
                best = Math.max(best, (long) h * width);
            }
            stack[size++] = i;
        }
        return best;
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
