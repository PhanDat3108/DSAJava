// DSA02013 - SỐ NGUYÊN TỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02013%20-%20S%E1%BB%90%20NGUY%C3%8AN%20T%E1%BB%90.cpp

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.StringJoiner;

public class DSA02013_SO_NGUYEN_TO {
    public static int count;
    public static List<Integer> primes = new ArrayList<>();
    public static List<String> results = new ArrayList<>();

    public static void xuLy(Scanner sc) {
        count = sc.nextInt();
        int index = sc.nextInt(), sum = sc.nextInt();
        primes.clear();
        results.clear();
        boolean[] composite = new boolean[sum + 1];
        for (int i = 2; i <= sum; i++) {
            if (composite[i]) {
                continue;
            }
            if (i > index) {
                primes.add(i);
            }
            for (long j = (long) i * i; j <= sum; j += i) {
                composite[(int) j] = true;
            }
        }
        backtrack(0, sum, new ArrayList<>());
        System.out.println(results.size());
        for (String s : results) {
            System.out.println(s);
        }
    }

    public static void backtrack(int start, int remain, List<Integer> path) {
        if (path.size() == count) {
            if (remain == 0) {
                StringJoiner s = new StringJoiner(" ");
                for (int v : path) {
                    s.add("" + v);
                }
                results.add(s.toString());
            }
            return;
        }
        for (int i = start; i < primes.size() && primes.get(i) <= remain; i++) {
            path.add(primes.get(i));
            backtrack(i + 1, remain - primes.get(i), path);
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
