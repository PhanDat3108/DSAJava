// DSA02031 - GHÉP CHỮ CÁI
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02031%20-%20GH%C3%89P%20CH%E1%BB%AE%20C%C3%81I.cpp

import java.util.Scanner;

public class DSA02031_GHEP_CHU_CAI {

    public static void xuLy(Scanner sc) {
        int N = sc.next().charAt(0) - 'A' + 1;
        backtrack(new char[N], new boolean[N], 0);
    }

    public static boolean vowel(char c) {
        return c == 'A' || c == 'E';
    }

    public static void backtrack(char[] arr, boolean[] used, int index) {
        if (index == arr.length) {
            System.out.println(new String(arr));
            return;
        }
        for (int i = 0; i < arr.length; i++) {
            if (!used[i]) {
                char c = (char) ('A' + i);
                if (index >= 2 && vowel(arr[index - 1]) && !vowel(arr[index - 2]) && !vowel(c)) {
                    continue;
                }
                used[i] = true;
                arr[index] = c;
                backtrack(arr, used, index + 1);
                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
