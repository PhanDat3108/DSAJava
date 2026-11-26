// CTDL_004 - DÃY CON TĂNG DẦN BẬC K
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/CTDL_004%20-%20D%C3%83Y%20CON%20T%C4%82NG%20D%E1%BA%A6N%20B%E1%BA%ACC%20K.cpp

import java.util.Scanner;

public class CTDL_004_DAY_CON_TANG_DAN_BAC_K {
    public static int[] arr;

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), K = sc.nextInt();
        arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(count(0, K, Long.MIN_VALUE));
    }

    public static long count(int start, int left, long last) {
        if (left == 0) {
            return 1;
        }
        long result = 0;
        for (int i = start; i <= arr.length - left; i++) {
            if (arr[i] > last) {
                result += count(i + 1, left - 1, arr[i]);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
