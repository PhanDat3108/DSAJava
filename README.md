# DSA Java — Sinh, Stack, Quay lui

129 lời giải Java độc lập, được chuyển từ kho [NgTienHungg/PTIT-Source — CodePTIT - DSA](https://github.com/NgTienHungg/PTIT-Source/tree/main/CodePTIT%20-%20DSA).

| Thư mục | Số bài | Nội dung |
| --- | ---: | --- |
| [Sinh](Sinh/) | 41 | Xâu nhị phân, tổ hợp, hoán vị, mã Gray, sinh số và cấu hình |
| [Stack](Stack/) | 38 | Ngăn xếp, biểu thức, dấu ngoặc, stack đơn điệu, histogram |
| [QuayLui](QuayLui/) | 50 | Quay lui, nhánh cận, đệ quy, mê cung, quân hậu, tập con |

## Phạm vi và nguồn

- Bao gồm đủ 99 tệp mang mã `DSA01*`, `DSA02*`, `DSA07*` có trong thư mục nguồn tại phiên bản đã lấy; không tự tạo các mã bị khuyết trong kho nguồn.
- Bổ sung `CTDL_001`, `CTDL_002`, `CTDL_004` và 27 bài phù hợp trong `Thực Hành` (tiền tố `TH_`).
- Bài giao thoa chỉ nằm trong một thư mục. Giữ nhóm mã của nguồn: chẳng hạn `DSA01015` sinh số bằng BFS, `DSA02041` dùng đệ quy có nhớ, `DSA07018` cộng đa thức bằng bảng hệ số. Không đưa các bài cây/đồ thị vào chỉ vì chúng dùng stack phụ trợ.
- Mỗi file ghi tên bài và đường dẫn C++ gốc cố định theo commit `c7b6c744247005b98558279dd1889e4390b2188f`. Danh mục đầy đủ nằm trong README của từng thư mục và [catalog.json](catalog.json).
- Các lời giải Java được viết lại để chạy độc lập; nguồn tham khảo C++ thuộc về tác giả kho gốc. Không gán giấy phép mới cho mã nguồn gốc.

## Phong cách viết code

- Dùng `Scanner sc` để nhập dữ liệu, `System.out.print` / `System.out.println` để xuất.
- Import cụ thể từng lớp cần dùng, ví dụ `import java.util.Scanner;` hoặc `import java.util.Stack;`. `import` cho phép viết tên ngắn của lớp thư viện; không phải tải thư viện từ Internet.
- Biến kích thước dùng `N`, `K`; mảng dùng `arr`; trạng thái đánh dấu dùng `used`; vị trí đang xét dùng `index`; biến đổi chỗ dùng `fix`.
- Hàm sinh dùng `sinh` / `sinhToHopKeTiep` / `sinhHoanViKeTiep`; hàm quay lui chủ yếu dùng `backtrack`. Các bài cần phần xử lý riêng gọi `xuLy(sc)` từ `main`.
- Các hàm và biến dùng chung khai báo `public static`. `main` ở cuối file; vòng lặp bộ test viết `while (T > 0)` rồi `T--`.
- Viết đủ dấu `{}` cho các nhánh và vòng lặp. Dùng vòng lặp thông thường thay cho stream, lambda và method reference.
- Các bài ngăn xếp dùng `Stack` hoặc mảng mô phỏng stack. Vẫn dùng `ArrayList`, `Map`, `BigInteger` ở những bài cần danh sách, bảng đếm hoặc số nguyên lớn.

Ví dụ khung chương trình:

```java
import java.util.Scanner;

public class Main {
    public static void sinh(int N, int K) {
        // Khởi tạo mảng arr, in cấu hình, rồi sinh cấu hình kế tiếp.
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T > 0) {
            T--;
            int N = sc.nextInt();
            int K = sc.nextInt();
            sinh(N, K);
            System.out.println();
        }
    }
}
```

Bản này ưu tiên cách trình bày dễ học bằng `Scanner` và xuất trực tiếp. Kết quả kiểm thử offline không khẳng định thời gian chạy trên giới hạn chấm của mọi bài.

## Chạy một bài

Cần JDK và Python 3. Mã Java tương thích Java 8 trở lên; bộ kiểm thử dùng JDK 9+ với `--release 8`.

```sh
python3 run.py DSA01001 < input.txt
```

Hoặc biên dịch/chạy trực tiếp từ thư mục gốc:

```sh
mkdir -p .build
javac -encoding UTF-8 -d .build Sinh/DSA01001_XAU_NHI_PHAN_KE_TIEP.java
java -cp .build DSA01001_XAU_NHI_PHAN_KE_TIEP < input.txt
```

Ví dụ đầu vào:

```text
3
011
111
0
```

Kết quả:

```text
100
000
1
```

Mỗi bài có `main` riêng, không có `package`, không phụ thuộc file Java khác. Tên file theo dạng `MA_BAI_TEN_BAI_VIET_HOA_KHONG_DAU.java`, ví dụ `DSA01001_XAU_NHI_PHAN_KE_TIEP.java`. Tên class trùng tên file. Các bài thực hành không có mã chính thức dùng dạng `TH_TEN_BAI.java`; lệnh `run.py` vẫn nhận mã định danh cũ trong danh mục. Cách đọc số bộ test `T`, đọc đến EOF hoặc chỉ đọc một bộ được giữ theo từng bài nguồn; không tự thêm `T` vào mọi bài.

## Xuất để nộp bài

Nếu hệ thống chấm yêu cầu class `Main`, xuất một file riêng:

```sh
python3 run.py DSA01001 --export-main /tmp/Main.java
```

Lệnh xuất sẽ từ chối ghi đè file đã có. Có thể tự đổi tên class thành `Main` và lưu thành `Main.java` khi nộp.

## Kiểm tra

```sh
python3 verify.py
```

Bộ kiểm thử biên dịch toàn bộ với `--release 8`, chạy 129 bộ kiểm thử theo bài, rồi chạy 3.573 trường hợp đối chiếu vét cạn/ngẫu nhiên có seed cố định. Các kiểm tra thêm bao gồm thứ tự hoán vị/tổ hợp, stack đơn điệu, đổi chữ số, chia nhóm, máy ATM và truy ngược ký tự. So sánh đầu ra bỏ qua khoảng trắng phân cách.

Đã chạy thành công bằng JDK 24.0.2 ở chế độ tương thích Java 8. Đây là kiểm thử offline, **chưa nộp và chưa xác nhận Accepted trên CodePTIT**. Những bài liệt kê có lượng kết quả tăng theo hàm mũ/giai thừa vẫn cần tuân theo giới hạn đề.

## Điều chỉnh khi chuyển từ C++

- `DSA01002`: kiểm tra biên khi đã ở tổ hợp cuối.
- `DSA01003`: đảo lại hậu tố sau khi đổi pivot để đúng hoán vị kế tiếp.
- `DSA01022`, `DSA01023`: tính hạng trực tiếp, tránh lỗi tiếp tục đếm sau khi tìm được cấu hình.
- `DSA01015`: lưu phần dư đã thăm để tránh sinh trùng vô hạn và không chuyển số dài sang kiểu số nguyên.
- `DSA02007`: thử đủ các vị trí đổi chữ số lớn nhất, tránh bỏ sót kết quả do tham lam.
- `DSA02009`: đánh dấu bằng cách gán từng phần tử vào đúng một nhóm; không tái sử dụng phần tử.
- `DSA02020`, các bài đếm/hạng lớn: dùng `BigInteger` tại nơi cần thiết; diện tích histogram dùng `long`.
- `DSA02021`: sửa truy ngược ở vị trí đầu của nửa sau, tránh đọc độ dài chưa được gán.
- `DSA02024`, `CTDL_004` và bản thực hành dãy tăng: dùng điều kiện tăng chặt.
- `DSA07008`: xử lý phép lũy thừa kết hợp từ phải sang trái.
- `DSA07024`: giữ điều kiện đường cưa theo cạnh ván của nguồn; chỉ chọn chiều cao `h` khi đoạn có bề rộng ít nhất `h`, không dùng công thức hình vuông tùy ý `min(h, width)`.
- `TH_ChuSoNguyenTo`: sinh đầy đủ các số chứa cả bốn chữ số 2, 3, 5, 7 và kết thúc lẻ, thay vì giới hạn bốn chữ số đầu là một hoán vị.
- Làm mới trạng thái giữa các bộ test, bảo vệ stack rỗng/chỉ số biên và loại bỏ các mảng kích thước cố định không cần thiết.

Với các bài có quy ước riêng, giữ hành vi nguồn: `DSA02014` in theo thứ tự duyệt và có thể in cùng từ ở các đường đi khác nhau; `DSA02015` chỉ nhận chuỗi hợp lệ dài ít nhất 2; `DSA07007` so sánh chuỗi sau khi bỏ ngoặc; `DSA07041` đếm dãy con không cần liên tiếp, còn `DSA07021` tìm đoạn liên tiếp.
