// DSA07019 - HÌNH CHỮ NHẬT LỚN NHẤT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07019%20-%20H%C3%8CNH%20CH%E1%BB%AE%20NH%E1%BA%ACT%20L%E1%BB%9AN%20NH%E1%BA%A4T.cpp

import java.util.Scanner;

public class DSA07019_HINH_CHU_NHAT_LON_NHAT {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print(hinhChuNhat(arr));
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
