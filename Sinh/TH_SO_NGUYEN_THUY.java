// TH_SoNguyenThuy - SỐ NGUYÊN THỦY
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/S%E1%BB%90%20NGUY%C3%8AN%20TH%E1%BB%A6Y.cpp

import java.util.ArrayDeque;
import java.util.Scanner;

public class TH_SO_NGUYEN_THUY {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        ArrayDeque<String> queue = new ArrayDeque<>();
        queue.add("4");
        queue.add("5");
        while (N-- > 0) {
            String s = queue.remove();
            System.out.print(s + new StringBuilder(s).reverse() + " ");
            queue.add(s + '4');
            queue.add(s + '5');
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
