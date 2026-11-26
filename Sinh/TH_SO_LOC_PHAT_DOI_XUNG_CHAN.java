// TH_LocPhatDoiXung - SỐ LỘC PHÁT ĐỐI XỨNG CHẴN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/S%E1%BB%90%20L%E1%BB%98C%20PH%C3%81T%20%C4%90%E1%BB%90I%20X%E1%BB%A8NG%20CH%E1%BA%B4N.cpp

import java.util.ArrayDeque;
import java.util.Scanner;

public class TH_SO_LOC_PHAT_DOI_XUNG_CHAN {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        ArrayDeque<String> queue = new ArrayDeque<>();
        queue.add("6");
        queue.add("8");
        while (N-- > 0) {
            String s = queue.remove();
            System.out.print(s + new StringBuilder(s).reverse() + " ");
            queue.add(s + '6');
            queue.add(s + '8');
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
