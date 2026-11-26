// CTDL_001 - THUẬT TOÁN SINH
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/CTDL_001%20-%20THU%E1%BA%ACT%20TO%C3%81N%20SINH.cpp

import java.util.Scanner;

public class CTDL_001_THUAT_TOAN_SINH {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        sinh(new char[N], 0);
    }

    public static void sinh(char[] arr, int index) {
        if (index == (arr.length + 1) / 2) {
            for (char c : arr) {
                System.out.print(c + " ");
            }
            System.out.println();
            return;
        }
        for (char c = '0'; c <= '1'; c++) {
            arr[index] = arr[arr.length - 1 - index] = c;
            sinh(arr, index + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
