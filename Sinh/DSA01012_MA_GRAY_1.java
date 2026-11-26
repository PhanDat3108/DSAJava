// DSA01012 - MÃ GRAY 1
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01012%20-%20M%C3%83%20GRAY%201.cpp

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DSA01012_MA_GRAY_1 {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        List<String> gray = new ArrayList<>();
        gray.add("");
        for (int bit = 0; bit < N; bit++) {
            int size = gray.size();
            for (int i = size - 1; i >= 0; i--) {
                gray.add("1" + gray.get(i));
            }
            for (int i = 0; i < size; i++) {
                gray.set(i, "0" + gray.get(i));
            }
        }
        for (String s : gray) {
            System.out.print(s + " ");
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
