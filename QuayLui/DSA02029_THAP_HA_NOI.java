// DSA02029 - THÁP HÀ NỘI
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02029%20-%20TH%C3%81P%20H%C3%80%20N%E1%BB%98I.cpp

import java.util.Scanner;

public class DSA02029_THAP_HA_NOI {

    public static void xuLy(Scanner sc) {
        thapHaNoi(sc.nextInt(), 'A', 'B', 'C');
    }

    public static void thapHaNoi(int N, char from, char spare, char to) {
        if (N == 0) {
            return;
        }
        thapHaNoi(N - 1, from, to, spare);
        System.out.println(from + " -> " + to);
        thapHaNoi(N - 1, spare, from, to);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
