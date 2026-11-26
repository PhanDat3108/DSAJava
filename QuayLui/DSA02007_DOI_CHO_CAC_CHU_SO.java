// DSA02007 - ĐỔI CHỖ CÁC CHỮ SỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02007%20-%20%C4%90%E1%BB%94I%20CH%E1%BB%96%20C%C3%81C%20CH%E1%BB%AE%20S%E1%BB%90.cpp

import java.util.Scanner;

public class DSA02007_DOI_CHO_CAC_CHU_SO {
    public static String best;

    public static void xuLy(Scanner sc) {
        int K = sc.nextInt();
        char[] arr = sc.next().toCharArray();
        best = new String(arr);
        backtrack(arr, 0, K);
        System.out.print(best);
    }

    public static void backtrack(char[] arr, int index, int left) {
        String current = new String(arr);
        if (current.compareTo(best) > 0) {
            best = current;
        }
        if (left == 0 || index == arr.length) {
            return;
        }
        char largest = arr[index];
        for (int i = index + 1; i < arr.length; i++) {
            largest = (char) Math.max(largest, arr[i]);
        }
        if (largest == arr[index]) {
            backtrack(arr, index + 1, left);
            return;
        }
        // Thử mọi vị trí chứa chữ số lớn nhất; một lựa chọn tham lam có thể bỏ sót đáp án.
        for (int i = arr.length - 1; i > index; i--) {
            if (arr[i] == largest) {
                char fix = arr[index];
                arr[index] = arr[i];
                arr[i] = fix;
                backtrack(arr, index + 1, left - 1);
                fix = arr[index];
                arr[index] = arr[i];
                arr[i] = fix;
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
