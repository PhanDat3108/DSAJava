// DSA01024 - ĐẶT TÊN - 1
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01024%20-%20%C4%90%E1%BA%B6T%20T%C3%8AN%20-%201.cpp

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.TreeSet;

public class DSA01024_DAT_TEN_1 {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), K = sc.nextInt();
        TreeSet<String> names = new TreeSet<>();
        for (int i = 0; i < N; i++) {
            names.add(sc.next());
        }
        String[] values = names.toArray(new String[0]);
        backtrack(values, K, 0, new ArrayList<>());
    }

    public static void backtrack(String[] values, int K, int start, List<String> path) {
        if (path.size() == K) {
            System.out.println(String.join(" ", path));
            return;
        }
        for (int i = start; i <= values.length - (K - path.size()); i++) {
            path.add(values[i]);
            backtrack(values, K, i + 1, path);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
