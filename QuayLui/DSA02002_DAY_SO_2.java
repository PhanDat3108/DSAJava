// DSA02002 - DÃY SỐ 2
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02002%20-%20D%C3%83Y%20S%E1%BB%90%202.cpp

import java.util.Scanner;

public class DSA02002_DAY_SO_2 {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        long[] arr = new long[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextLong();
        }
        thuGon(arr);
    }

    public static void thuGon(long[] arr) {
        if (arr.length == 0) {
            return;
        }

        long[] temp = new long[arr.length - 1];
        for (int i = 0; i < temp.length; i++) {
            temp[i] = arr[i] + arr[i + 1];
        }
        thuGon(temp);
        print(arr);
    }

    public static void print(long[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(arr[i]);
        }
        System.out.print("] ");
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
