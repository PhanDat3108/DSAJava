// DSA02039 - PHÂN TÍCH SỐ 2
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02039%20-%20PH%C3%82N%20T%C3%8DCH%20S%E1%BB%90%202.cpp

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.StringJoiner;

public class DSA02039_PHAN_TICH_SO_2 {
    public static List<String> results = new ArrayList<>();

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        results.clear();
        backtrack(N, N, new ArrayList<>());
        System.out.println(results.size());
        for (String s : results) {
            System.out.print(s + " ");
        }
    }

    public static void backtrack(int remaining, int limit, List<Integer> path) {
        if (remaining == 0) {
            StringJoiner line = new StringJoiner(" ", "(", ")");
            for (int v : path) {
                line.add(Integer.toString(v));
            }
            results.add(line.toString());
            return;
        }
        for (int v = Math.min(limit, remaining); v >= 1; v--) {
            path.add(v);
            backtrack(remaining - v, v, path);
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
