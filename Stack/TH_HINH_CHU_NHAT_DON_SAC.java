// TH_HinhChuNhatDonSac - HÌNH CHỮ NHẬT ĐƠN SẮC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/H%C3%8CNH%20CH%E1%BB%AE%20NH%E1%BA%ACT%20%C4%90%C6%A0N%20S%E1%BA%AEC.cpp

import java.util.Scanner;

public class TH_HINH_CHU_NHAT_DON_SAC {

    public static void xuLy(Scanner sc) {
        int height = sc.nextInt(), N = sc.nextInt();
        int[] arr = new int[N], b = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
            b[i] = height - arr[i];
        }
        System.out.println(Math.max(hinhChuNhat(arr), hinhChuNhat(b)));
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
        xuLy(sc);
    }
}
