// DSA02045 - TẬP CON CỦA XÂU KÝ TỰ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02045%20-%20T%E1%BA%ACP%20CON%20C%E1%BB%A6A%20X%C3%82U%20K%C3%9D%20T%E1%BB%B0.cpp

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class DSA02045_TAP_CON_CUA_XAU_KY_TU {
    public static List<String> results = new ArrayList<>();

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        String s = sc.next();
        results.clear();
        backtrack(s, 0, new StringBuilder());
        Collections.sort(results);
        for (String v : results) {
            System.out.print(v + " ");
        }
    }

    public static void backtrack(String s, int index, StringBuilder path) {
        if (index == s.length()) {
            if (path.length() > 0) {
                results.add(path.toString());
            }
            return;
        }
        backtrack(s, index + 1, path);
        path.append(s.charAt(index));
        backtrack(s, index + 1, path);
        path.setLength(path.length() - 1);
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
