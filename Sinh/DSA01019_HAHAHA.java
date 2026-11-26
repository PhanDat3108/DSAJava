// DSA01019 - HAHAHA
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01019%20-%20HAHAHA.cpp

import java.util.Scanner;

public class DSA01019_HAHAHA {

    public static void xuLy(Scanner sc) {
        sinh(new char[sc.nextInt()], 0);
    }

    public static void sinh(char[] arr, int index) {
        if (index == arr.length) {
            String s = new String(arr);
            if (!s.isEmpty()
                    && s.charAt(0) == 'H'
                    && s.charAt(s.length() - 1) == 'A'
                    && !s.contains("HH")) {
                System.out.println(s);
            }
            return;
        }
        for (char c : "AH".toCharArray()) {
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
