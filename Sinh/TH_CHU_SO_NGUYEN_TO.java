// TH_ChuSoNguyenTo - CHỮ SỐ NGUYÊN TỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/CH%E1%BB%AE%20S%E1%BB%90%20NGUY%C3%8AN%20T%E1%BB%90.cpp

import java.util.Scanner;

public class TH_CHU_SO_NGUYEN_TO {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        for (int length = 4; length <= N; length++) {
            sinh(new char[length], 0, 0);
        }
    }

    public static final char[] DIGITS = {'2', '3', '5', '7'};

    public static void sinh(char[] arr, int index, int mask) {
        if (Integer.bitCount(mask) + arr.length - index < 4) {
            return;
        }
        if (index == arr.length) {
            if (mask == 15 && arr[index - 1] != '2') {
                System.out.println(new String(arr));
            }
            return;
        }
        for (int i = 0; i < 4; i++) {
            arr[index] = DIGITS[i];
            sinh(arr, index + 1, mask | (1 << i));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
