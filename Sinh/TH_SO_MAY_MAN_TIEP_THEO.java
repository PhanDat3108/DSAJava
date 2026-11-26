// TH_SoMayManTiepTheo - SỐ MAY MẮN TIẾP THEO
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/S%E1%BB%90%20MAY%20M%E1%BA%AEN%20TI%E1%BA%BEP%20THEO.cpp

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class TH_SO_MAY_MAN_TIEP_THEO {
    public static long bound;
    public static List<Long> lucky = new ArrayList<>();

    public static void xuLy(Scanner sc) {
        long a = sc.nextLong(), b = sc.nextLong();
        bound = b;
        lucky.clear();
        sinh(0);
        Collections.sort(lucky);
        BigInteger answer = BigInteger.ZERO;
        for (long v : lucky) {
            if (v < a) {
                continue;
            }
            long end = Math.min(v, b);
            answer = answer.add(BigInteger.valueOf(end - a + 1).multiply(BigInteger.valueOf(v)));
            if (end == b) {
                break;
            }
            a = end + 1;
        }
        System.out.println(answer);
    }

    public static void sinh(long value) {
        if (value > 0) {
            lucky.add(value);
        }
        if (value >= bound) {
            return;
        }
        for (int d : new int[] {4, 7}) {
            if (value <= (Long.MAX_VALUE - d) / 10) {
                sinh(value * 10 + d);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
