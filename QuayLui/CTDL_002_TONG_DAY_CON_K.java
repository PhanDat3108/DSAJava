// CTDL_002 - Tổng dãy con = K
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/CTDL_002%20-%20T%E1%BB%95ng%20d%C3%A3y%20con%20%3D%20K.cpp

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CTDL_002_TONG_DAY_CON_K {
    public static int[] arr;
    public static long target, count;

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        target = sc.nextLong();
        arr = new int[N];
        count = 0;
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        backtrack(0, 0, new ArrayList<>());
        System.out.println(count);
    }

    public static void backtrack(int index, long sum, List<Integer> path) {
        if (index == arr.length) {
            if (sum == target) {
                count++;
                for (int v : path) {
                    System.out.print(v + " ");
                }
                System.out.println();
            }
            return;
        }
        backtrack(index + 1, sum, path);
        path.add(arr[index]);
        backtrack(index + 1, sum + arr[index], path);
        path.remove(path.size() - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
