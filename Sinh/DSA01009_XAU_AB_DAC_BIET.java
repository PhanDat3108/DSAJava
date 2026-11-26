// DSA01009 - XÂU AB ĐẶC BIỆT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01009%20-%20X%C3%82U%20AB%20%C4%90%E1%BA%B6C%20BI%E1%BB%86T.cpp

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DSA01009_XAU_AB_DAC_BIET {
    public static int K;
    public static List<String> results = new ArrayList<>();

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        K = sc.nextInt();
        results.clear();
        sinh(new char[N], 0, 0, 0);
        System.out.println(results.size());
        for (String s : results) {
            System.out.println(s);
        }
    }

    public static void sinh(char[] arr, int index, int run, int kiemTra) {
        if (kiemTra > 1) {
            return;
        }
        if (index == arr.length) {
            if (kiemTra == 1) {
                results.add(new String(arr));
            }
            return;
        }
        arr[index] = 'A';
        sinh(arr, index + 1, run + 1, kiemTra + (run + 1 >= K ? 1 : 0));
        arr[index] = 'B';
        sinh(arr, index + 1, 0, kiemTra);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
