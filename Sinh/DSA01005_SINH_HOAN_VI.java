// DSA01005 - SINH HOÁN VỊ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01005%20-%20SINH%20HO%C3%81N%20V%E1%BB%8A.cpp

import java.util.Scanner;

public class DSA01005_SINH_HOAN_VI {
    public static void sinh(int N) {
        int[] arr = new int[N];
        for (int k = 0; k < N; k++) {
            arr[k] = k + 1;
        }
        while (true) {
            for (int x : arr) {
                System.out.print(x);
            }
            System.out.print(" ");
            int index = N - 2;
            while (index >= 0 && arr[index] > arr[index + 1]) {
                index--;
            }
            if (index < 0) {
                return;
            }
            for (int m = N - 1; m > index; m--) {
                if (arr[m] > arr[index]) {
                    int fix = arr[index];
                    arr[index] = arr[m];
                    arr[m] = fix;
                    break;
                }
            }
            int right = N - 1;
            int left = index + 1;
            while (right > left) {
                int fix2 = arr[right];
                arr[right] = arr[left];
                arr[left] = fix2;
                right--;
                left++;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T > 0) {
            T--;
            int N = sc.nextInt();
            sinh(N);
            System.out.println();
        }
    }
}
