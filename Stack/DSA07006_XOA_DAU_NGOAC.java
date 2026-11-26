// DSA07006 - XÓA DẤU NGOẶC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07006%20-%20X%C3%93A%20D%E1%BA%A4U%20NGO%E1%BA%B6C.cpp

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;
import java.util.TreeSet;

public class DSA07006_XOA_DAU_NGOAC {
    public static String s;
    public static List<int[]> pairs = new ArrayList<>();
    public static TreeSet<String> results = new TreeSet<>();

    public static void xuLy(Scanner sc) {
        s = sc.next();
        pairs.clear();
        results.clear();
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else if (s.charAt(i) == ')') {
                pairs.add(new int[] {stack.pop(), i});
            }
        }
        backtrack(0, false, new boolean[s.length()]);
        for (String result : results) {
            System.out.println(result);
        }
    }

    public static void backtrack(int index, boolean removed, boolean[] skip) {
        if (index == pairs.size()) {
            if (removed) {
                StringBuilder result = new StringBuilder();
                for (int i = 0; i < s.length(); i++) {
                    if (!skip[i]) {
                        result.append(s.charAt(i));
                    }
                }
                results.add(result.toString());
            }
            return;
        }
        backtrack(index + 1, removed, skip);
        int[] pair = pairs.get(index);
        skip[pair[0]] = skip[pair[1]] = true;
        backtrack(index + 1, true, skip);
        skip[pair[0]] = skip[pair[1]] = false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
