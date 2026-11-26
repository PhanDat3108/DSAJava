// DSA02034 - TRÒ CHƠI VỚI CÁC CON SỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02034%20-%20TR%C3%92%20CH%C6%A0I%20V%E1%BB%9AI%20C%C3%81C%20CON%20S%E1%BB%90.cpp

import java.util.Scanner;

public class DSA02034_TRO_CHOI_VOI_CAC_CON_SO {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        backtrack(new int[N], new boolean[N + 1], 0);
    }

    public static void backtrack(int[] arr, boolean[] used, int index) {
        if (index == arr.length) {
            for (int v : arr) {
                System.out.print(v);
            }
            System.out.println();
            return;
        }
        for (int v = 1; v <= arr.length; v++) {
            if (!used[v] && (index == 0 || Math.abs(v - arr[index - 1]) != 1)) {
                used[v] = true;
                arr[index] = v;
                backtrack(arr, used, index + 1);
                used[v] = false;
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
