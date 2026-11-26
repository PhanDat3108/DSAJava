// DSA02022 - NGÀY ĐẶC BIỆT
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/DSA02022%20-%20NG%C3%80Y%20%C4%90%E1%BA%B6C%20BI%E1%BB%86T.cpp

import java.util.Scanner;

public class DSA02022_NGAY_DAC_BIET {

    public static void xuLy(Scanner sc) {
        backtrack(new char[8], 0);
    }

    public static void backtrack(char[] arr, int index) {
        if (index == 8) {
            String s = new String(arr);
            int d = Integer.parseInt(s.substring(0, 2)), m = Integer.parseInt(s.substring(2, 4));
            if (d > 0 && d <= 31 && m > 0 && m <= 12 && arr[4] == '2') {
                System.out.println(
                        s.substring(0, 2) + "/" + s.substring(2, 4) + "/" + s.substring(4));
            }
            return;
        }
        for (char c : new char[] {'0', '2'}) {
            arr[index] = c;
            backtrack(arr, index + 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        xuLy(sc);
    }
}
