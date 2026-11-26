// TH_SoLocPhat - SỐ LỘC PHÁT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/S%E1%BB%90%20L%E1%BB%98C%20PH%C3%81T.cpp

import java.math.BigInteger;
import java.util.Scanner;

public class TH_SO_LOC_PHAT {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        System.out.println(BigInteger.ONE.shiftLeft(N));
        sinh(new char[N], 0);
    }

    public static void sinh(char[] arr, int index) {
        if (index == arr.length) {
            System.out.print(new String(arr) + " ");
            return;
        }
        for (char c : new char[] {'6', '8'}) {
            arr[index] = c;
            sinh(arr, index + 1);
        }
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
