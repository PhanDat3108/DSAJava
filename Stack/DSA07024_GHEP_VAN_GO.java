// DSA07024 - GHÉP VÁN GỖ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07024%20-%20GH%C3%89P%20V%C3%81N%20G%E1%BB%96.cpp
// Chỉ cưa ngang theo cạnh của một miếng gỗ: chọn h khi bề rộng >= h.

import java.util.Scanner;

public class DSA07024_GHEP_VAN_GO {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int[] stack = new int[N + 1];
        int size = 0, best = 0;
        for (int i = 0; i <= N; i++) {
            int current = i == N ? 0 : arr[i];
            while (size > 0 && arr[stack[size - 1]] >= current) {
                int h = arr[stack[--size]], width = size == 0 ? i : i - stack[size - 1] - 1;
                if (width >= h) {
                    best = Math.max(best, h);
                }
            }
            stack[size++] = i;
        }
        System.out.print(best);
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
