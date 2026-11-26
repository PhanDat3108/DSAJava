// DSA02041 - BIẾN ĐỔI VỀ 1
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02041%20-%20BI%E1%BA%BEN%20%C4%90%E1%BB%94I%20V%E1%BB%80%201.cpp
// Bài thuộc dãy mã DSA02; dùng đệ quy có nhớ thay cho BFS lặp trạng thái.

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class DSA02041_BIEN_DOI_VE_1 {
    public static Map<Integer, Integer> memo = new HashMap<>();

    public static void xuLy(Scanner sc) {
        System.out.print(demBuoc(sc.nextInt()));
    }

    public static int demBuoc(int N) {
        if (N <= 1) {
            return 0;
        }
        if (memo.containsKey(N)) {
            return memo.get(N);
        }
        int answer = N - 1;
        if (N >= 2) {
            answer = Math.min(answer, N % 2 + 1 + demBuoc(N / 2));
        }
        if (N >= 3) {
            answer = Math.min(answer, N % 3 + 1 + demBuoc(N / 3));
        }
        memo.put(N, answer);
        return answer;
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
