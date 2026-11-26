// DSA02032 - TỔ HỢP SỐ CÓ TỔNG BẰNG X
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02032%20-%20T%E1%BB%94%20H%E1%BB%A2P%20S%E1%BB%90%20C%C3%93%20T%E1%BB%94NG%20B%E1%BA%B0NG%20X.cpp

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.StringJoiner;

public class DSA02032_TO_HOP_SO_CO_TONG_BANG_X {
    public static int[] arr;
    public static List<String> results = new ArrayList<>();

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), target = sc.nextInt();
        arr = new int[N];
        results.clear();
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        backtrack(0, target, new ArrayList<>());
        if (results.isEmpty()) {
            System.out.print(-1);
        } else {
            System.out.print(results.size() + " ");
            for (String s : results) {
                System.out.print(s);
            }
        }
    }

    public static void backtrack(int start, int remaining, List<Integer> path) {
        if (remaining == 0) {
            StringJoiner s = new StringJoiner(" ", "{", "} ");
            for (int v : path) {
                s.add(Integer.toString(v));
            }
            results.add(s.toString());
            return;
        }
        for (int i = start; i < arr.length && arr[i] <= remaining; i++) {
            if (arr[i] <= 0 || (i > start && arr[i] == arr[i - 1])) {
                continue;
            }
            path.add(arr[i]);
            backtrack(i, remaining - arr[i], path);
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
