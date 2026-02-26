import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuanLyDanhMucThuocB2 {
    // Bệnh viện nhận được các lô hàng thuốc từ nhiều nguồn khác nhau, dẫn đến việc
    // tên thuốc bị trùng lặp trong danh sách nhập kho.
    public static List<String> locvaSapXepThuoc(List<String> danhSachNhap) {
        // Xử lý để tạo ra một danh sách mới chỉ chứa tên các loại thuốc duy nhất (không
        // trùng).
        ArrayList<String> danhSachKhongTrung = new ArrayList<>();
        for (String thuoc : danhSachNhap) {
            if (!danhSachKhongTrung.contains(thuoc)) {
                danhSachKhongTrung.add(thuoc);
            }

        }
        // Sắp xếp danh sách thuốc này theo thứ tự bảng chữ cái (A-Z).
        Collections.sort(danhSachKhongTrung);
        return danhSachKhongTrung;
    }

    public static void main(String[] args) {
        List<String> input = new ArrayList<>();
        // Viết phương thức nhận vào một List chứa tên các loại thuốc
        input.add("Paracetamol");
        input.add("Ibuprofen");
        input.add("Panadol");
        input.add("Paracetamol");
        input.add("Aspirin");
        input.add("Ibuprofen");

        System.out.println("Input: " + input);
        List<String> ketQua = locvaSapXepThuoc(input);
        System.out.println("Output" + ketQua);

    }

}
