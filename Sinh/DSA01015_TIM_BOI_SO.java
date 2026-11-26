// DSA01015 - TÌM BỘI SỐ
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA01015%20-%20T%C3%8CM%20B%E1%BB%98I%20S%E1%BB%90.cpp
// Sinh theo độ dài bằng BFS phần dư; chỉ giữ tối đa n trạng thái.

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Scanner;

public class DSA01015_TIM_BOI_SO {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        int[] parent = new int[N];
        char[] digit = new char[N];
        Arrays.fill(parent, -2);
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        int first = 9 % N;
        parent[first] = -1;
        digit[first] = '9';
        queue.add(first);
        while (parent[0] == -2) {
            int r = queue.remove();
            for (int d : new int[] {0, 9}) {
                int next = (int) (((long) r * 10 + d) % N);
                if (parent[next] != -2) {
                    continue;
                }
                parent[next] = r;
                digit[next] = (char) ('0' + d);
                queue.add(next);
            }
        }
        StringBuilder answer = new StringBuilder();
        for (int r = 0; r != -1; r = parent[r]) {
            answer.append(digit[r]);
        }
        System.out.print(answer.reverse());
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
