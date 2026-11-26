// DSA02036 - DÃY CON CÓ TỔNG LẺ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02036%20-%20D%C3%83Y%20CON%20C%C3%93%20T%E1%BB%94NG%20L%E1%BA%BA.cpp

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class DSA02036_DAY_CON_CO_TONG_LE {
    public static int[] arr;
    public static List<List<Integer>> results = new ArrayList<>();

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        arr = new int[N];
        results.clear();
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        for (int l = 0, r = N - 1; l < r; l++, r--) {
            int fix = arr[l];
            arr[l] = arr[r];
            arr[r] = fix;
        }
        backtrack(0, 0, new ArrayList<>());
        Collections.sort(
                results,
                new Comparator<List<Integer>>() {
                    @Override
                    public int compare(List<Integer> x, List<Integer> y) {
                        for (int i = 0; i < Math.min(x.size(), y.size()); i++) {
                            int c = Integer.compare(x.get(i), y.get(i));
                            if (c != 0) {
                                return c;
                            }
                        }
                        return Integer.compare(x.size(), y.size());
                    }
                });
        List<Integer> previous = null;
        for (List<Integer> row : results) {
            if (row.equals(previous)) {
                continue;
            }
            for (int v : row) {
                System.out.print(v + " ");
            }
            System.out.println();
            previous = row;
        }
    }

    public static boolean nguyenTo(long value) {
        if (value < 2) {
            return false;
        }
        for (long d = 2; d <= value / d; d++) {
            if (value % d == 0) {
                return false;
            }
        }
        return true;
    }

    public static void backtrack(int start, long sum, List<Integer> path) {
        if (!path.isEmpty() && sum % 2 != 0) {
            results.add(new ArrayList<>(path));
        }
        for (int i = start; i < arr.length; i++) {
            path.add(arr[i]);
            backtrack(i + 1, sum + arr[i], path);
            path.remove(path.size() - 1);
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
