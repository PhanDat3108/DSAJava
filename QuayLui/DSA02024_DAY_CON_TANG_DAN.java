// DSA02024 - DÃY CON TĂNG DẦN
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02024%20-%20D%C3%83Y%20CON%20T%C4%82NG%20D%E1%BA%A6N.cpp
// Dãy tăng được hiểu là tăng chặt; sắp kết quả theo thứ tự từ điển của chuỗi.

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.StringJoiner;

public class DSA02024_DAY_CON_TANG_DAN {
    public static int[] arr;
    public static List<String> results = new ArrayList<>();

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        arr = new int[N];
        results.clear();
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        backtrack(0, new ArrayList<>());
        Collections.sort(results);
        for (String s : results) {
            System.out.println(s);
        }
    }

    public static void backtrack(int start, List<Integer> path) {
        if (path.size() >= 2) {
            StringJoiner s = new StringJoiner(" ");
            for (int v : path) {
                s.add("" + v);
            }
            results.add(s.toString());
        }
        for (int i = start; i < arr.length; i++) {
            if (path.isEmpty() || arr[i] > path.get(path.size() - 1)) {
                path.add(arr[i]);
                backtrack(i + 1, path);
                path.remove(path.size() - 1);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
