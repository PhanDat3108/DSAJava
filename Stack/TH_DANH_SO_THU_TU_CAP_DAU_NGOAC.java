// TH_DanhSoCapNgoac - ĐÁNH SỐ THỨ TỰ CẶP DẤU NGOẶC
// Nguồn tham khảo:
// https://github.com/NgTienHungg/PTIT-Source/blob/c7b6c744247005b98558279dd1889e4390b2188f/CodePTIT%20-%20DSA/Th%E1%BB%B1c%20H%C3%A0nh/%C4%90%C3%81NH%20S%E1%BB%90%20TH%E1%BB%A8%20T%E1%BB%B0%20C%E1%BA%B6P%20D%E1%BA%A4U%20NGO%E1%BA%B6C.cpp

import java.util.Scanner;
import java.util.Stack;

public class TH_DANH_SO_THU_TU_CAP_DAU_NGOAC {

    public static void xuLy(Scanner sc) {
        String s = sc.nextLine();
        int next = 0;
        Stack<Integer> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(++next);
                System.out.print(next + " ");
            } else if (c == ')') {
                System.out.print(stack.pop() + " ");
            }
        }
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
