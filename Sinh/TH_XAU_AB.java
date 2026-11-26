// TH_XauAB - XÂU AB
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/X%C3%82U%20AB.cpp

import java.util.Scanner;

public class TH_XAU_AB {
    public static boolean first;

    public static void xuLy(Scanner sc) {
        first = true;
        sinh(new char[sc.nextInt()], 0);
    }

    public static void sinh(char[] arr, int index) {
        if (index == arr.length) {
            if (!first) {
                System.out.print(",");
            }
            first = false;
            System.out.print(new String(arr));
            return;
        }
        for (char c = 'A'; c <= 'B'; c++) {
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
