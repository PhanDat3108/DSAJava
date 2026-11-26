// TH_CaroNgang - TRÒ CHƠI CARO “NGANG”
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/TR%C3%92%20CH%C6%A0I%20CARO%20%E2%80%9CNGANG%E2%80%9D.cpp

import java.util.Scanner;

public class TH_TRO_CHOI_CARO_NGANG {
    public static char winner;

    public static void xuLy(Scanner sc) {
        int N = sc.nextInt();
        winner = sc.next().charAt(0);
        sinh(new char[N], 0);
    }

    public static void sinh(char[] arr, int index) {
        if (index == arr.length) {
            int x = 0, o = 0, run = 0;
            char previous = 0;
            for (char c : arr) {
                run = c == previous ? run + 1 : 1;
                previous = c;
                if (c == 'X') {
                    x = Math.max(x, run);
                } else {
                    o = Math.max(o, run);
                }
            }
            if ((winner == 'X' && x >= 5 && x > o) || (winner == 'O' && o >= 5 && o > x)) {
                System.out.println(new String(arr));
            }
            return;
        }
        for (char c : new char[] {'O', 'X'}) {
            arr[index] = c;
            sinh(arr, index + 1);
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
