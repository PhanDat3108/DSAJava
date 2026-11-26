// DSA07018 - TỔNG ĐA THỨC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA07018%20-%20T%E1%BB%94NG%20%C4%90A%20TH%E1%BB%A8C.cpp
// Giữ bài trong nhóm mã DSA07 của nguồn; cộng đa thức bằng bảng hệ số.

import java.util.Collections;
import java.util.Map;
import java.util.Scanner;
import java.util.StringJoiner;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DSA07018_TONG_DA_THUC {

    public static void xuLy(Scanner sc) {
        TreeMap<Integer, Long> terms = new TreeMap<>(Collections.reverseOrder());
        Pattern pattern = Pattern.compile("(\\d+)\\s*\\*\\s*x\\s*\\^\\s*(\\d+)");
        for (int line = 0; line < 2; line++) {
            Matcher match = pattern.matcher(sc.nextLine());
            while (match.find()) {
                int bac = Integer.parseInt(match.group(2));
                long heSo = Long.parseLong(match.group(1));
                if (!terms.containsKey(bac)) {
                    terms.put(bac, 0L);
                }
                terms.put(bac, terms.get(bac) + heSo);
            }
        }
        StringJoiner result = new StringJoiner(" + ");
        for (Map.Entry<Integer, Long> term : terms.entrySet()) {
            if (term.getValue() != 0) {
                result.add(term.getValue() + "*x^" + term.getKey());
            }
        }
        System.out.print(result);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        sc.nextLine();
        while (T > 0) {
            T--;
            xuLy(sc);
            System.out.println();
        }
    }
}
