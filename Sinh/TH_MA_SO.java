// TH_MaSo - MÃ SỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/M%C3%83%20S%E1%BB%90.cpp

import java.util.Scanner;

public class TH_MA_SO {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        words(new char[N], new boolean[N], 0);
    }

    public static void words(char[] arr, boolean[] used, int index) {
        if (index == arr.length) {
            numbers(new String(arr), new char[arr.length], 0);
            return;
        }
        for (int i = 0; i < arr.length; i++) {
            if (!used[i]) {
                used[i] = true;
                arr[index] = (char) ('A' + i);
                words(arr, used, index + 1);
                used[i] = false;
            }
        }
    }

    public static void numbers(String word, char[] arr, int index) {
        if (index == arr.length) {
            System.out.println(word + new String(arr));
            return;
        }
        for (int i = 1; i <= arr.length; i++) {
            arr[index] = (char) ('0' + i);
            numbers(word, arr, index + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
