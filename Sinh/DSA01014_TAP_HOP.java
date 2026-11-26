// DSA01014 - TẬP HỢP
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01014%20-%20T%E1%BA%ACP%20H%E1%BB%A2P.cpp

import java.util.Scanner;

public class DSA01014_TAP_HOP {

    public static void xuLy(Scanner sc) {
        while (true) {
            if (!sc.hasNext()) {
                return;
            }
            String token = sc.next();
            int N = Integer.parseInt(token), K = sc.nextInt(), sum = sc.nextInt();
            if (N == 0 && K == 0 && sum == 0) {
                return;
            }
            System.out.println(count(1, N, K, sum));
        }
    }

    public static long count(int start, int N, int K, int sum) {
        if (K == 0) {
            return sum == 0 ? 1 : 0;
        }
        if (sum < 0 || N - start + 1 < K) {
            return 0;
        }
        long answer = 0;
        for (int v = start; v <= N - K + 1; v++) {
            answer += count(v + 1, N, K - 1, sum - v);
        }
        return answer;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
