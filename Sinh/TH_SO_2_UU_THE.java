// TH_So2UuThe - SỐ 2 ƯU THẾ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/S%E1%BB%90%202%20%C6%AFU%20TH%E1%BA%BE.cpp

import java.util.ArrayDeque;
import java.util.Scanner;

public class TH_SO_2_UU_THE {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        ArrayDeque<String> queue = new ArrayDeque<>();
        queue.add("1");
        queue.add("2");
        while (N > 0) {
            String s = queue.remove();
            int twos = 0;
            for (char c : s.toCharArray()) {
                if (c == '2') {
                    twos++;
                }
            }
            if (2 * twos > s.length()) {
                System.out.print(s + " ");
                N--;
            }
            for (char c = '0'; c <= '2'; c++) {
                queue.add(s + c);
            }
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
