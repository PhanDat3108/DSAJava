// DSA02015 - LOẠI BỎ DẤU NGOẶC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02015%20-%20LO%E1%BA%A0I%20B%E1%BB%8E%20D%E1%BA%A4U%20NGO%E1%BA%B6C.cpp

import java.util.Scanner;
import java.util.TreeSet;

public class DSA02015_LOAI_BO_DAU_NGOAC {
    public static int best;
    public static TreeSet<String> results = new TreeSet<>();

    public static void xuLy(Scanner sc) {
        String s = sc.next();
        best = 0;
        results.clear();
        backtrack(s, 0);
        if (results.isEmpty()) {
            System.out.print(-1);
        } else {
            for (String v : results) {
                System.out.print(v + " ");
            }
        }
    }

    public static boolean kiemTra(String s) {
        if (s.length() < 2) {
            return false;
        }
        int balance = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') {
                balance++;
            } else if (c == ')' && --balance < 0) {
                return false;
            }
        }
        return balance == 0;
    }

    public static void backtrack(String s, int start) {
        if (s.length() < best) {
            return;
        }
        if (kiemTra(s)) {
            if (s.length() > best) {
                best = s.length();
                results.clear();
            }
            results.add(s);
            return;
        }
        for (int i = start; i < s.length(); i++) {
            if (s.charAt(i) != '(' && s.charAt(i) != ')') {
                continue;
            }
            if (i > start && s.charAt(i) == s.charAt(i - 1)) {
                continue;
            }
            backtrack(s.substring(0, i) + s.substring(i + 1), i);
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
