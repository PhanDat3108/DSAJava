// TH_ToHopNguoc - TỔ HỢP “NGƯỢC”
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/T%E1%BB%94%20H%E1%BB%A2P%20%E2%80%9CNG%C6%AF%E1%BB%A2C%E2%80%9D.cpp

import java.util.Scanner;

public class TH_TO_HOP_NGUOC {

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt(), K = sc.nextInt();
        int[] arr = new int[K];
        if (K > N) {
            return;
        }
        for (int i = 0; i < K; i++) {
            arr[i] = N - K + i + 1;
        }
        while (true) {
            for (int v : arr) {
                System.out.print(v + " ");
            }
            System.out.println();
            int index = K - 1;
            while (index >= 0 && arr[index] == (index == 0 ? 1 : arr[index - 1] + 1)) {
                index--;
            }
            if (index < 0) {
                break;
            }
            arr[index]--;
            for (int i = index + 1; i < K; i++) {
                arr[i] = N - K + i + 1;
            }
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
