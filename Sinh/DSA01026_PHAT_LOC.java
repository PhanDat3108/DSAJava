// DSA01026 - PHÁT LỘC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01026%20-%20PH%C3%81T%20L%E1%BB%98C.cpp

import java.util.Scanner;

public class DSA01026_PHAT_LOC {

    public static void xuLy(Scanner sc) {
        sinh(new char[sc.nextInt()], 0);
    }

    public static void sinh(char[] arr, int index) {
        if (index == arr.length) {
            String s = new String(arr);
            if (!s.isEmpty()
                    && s.charAt(0) == '8'
                    && s.charAt(s.length() - 1) == '6'
                    && !s.contains("88")
                    && !s.contains("6666")) {
                System.out.println(s);
            }
            return;
        }
        for (char c : "68".toCharArray()) {
            arr[index] = c;
            sinh(arr, index + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
