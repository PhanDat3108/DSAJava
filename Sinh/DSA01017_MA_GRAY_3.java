// DSA01017 - MÃ GRAY 3
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01017%20-%20M%C3%83%20GRAY%203.cpp

import java.util.Scanner;

public class DSA01017_MA_GRAY_3 {

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        char[] result = s.toCharArray();
        for (int i = 1; i < s.length(); i++) {
            result[i] = (char) ('0' + ((s.charAt(i) - '0') ^ (s.charAt(i - 1) - '0')));
        }
        System.out.print(new String(result));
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
