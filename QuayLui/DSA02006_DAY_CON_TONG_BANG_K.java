// DSA02006 - DÃY CON TỔNG BẰNG K
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02006%20-%20D%C3%83Y%20CON%20T%E1%BB%94NG%20B%E1%BA%B0NG%20K.cpp

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.StringJoiner;

public class DSA02006_DAY_CON_TONG_BANG_K {
    public static int[] arr;
    public static long target;
    public static boolean found;

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        target = sc.nextLong();
        arr = new int[N];
        found = false;
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        backtrack(0, 0, new ArrayList<>());
        if (!found) {
            System.out.print(-1);
        }
    }

    public static void backtrack(int index, long sum, List<Integer> path) {
        if (index == arr.length) {
            if (sum == target) {
                found = true;
                StringJoiner s = new StringJoiner(" ", "[", "] ");
                for (int v : path) {
                    s.add(Integer.toString(v));
                }
                System.out.print(s);
            }
            return;
        }
        path.add(arr[index]);
        backtrack(index + 1, sum + arr[index], path);
        path.remove(path.size() - 1);
        backtrack(index + 1, sum, path);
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
