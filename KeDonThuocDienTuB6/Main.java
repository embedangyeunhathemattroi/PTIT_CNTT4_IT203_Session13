package KeDonThuocDienTuB6;

import java.util.*;

public class Main {

    static List<Medicine> cart = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n ỨNG DỤNG KÊ ĐƠN THUỐC ");
            System.out.println("1. Thêm thuốc");
            System.out.println("2. Điều chỉnh số lượng");
            System.out.println("3. Xóa thuốc");
            System.out.println("4. In hóa đơn");
            System.out.println("5. Tìm thuốc giá rẻ (<50.000)");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addMedicine();
                    break;
                case 2:
                    updateQuantity();
                    break;
                case 3:
                    removeMedicine();
                    break;
                case 4:
                    printInvoice();
                    break;
                case 5:
                    findCheapMedicine();
                    break;
                case 0:
                    System.out.println("Kết thúc.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 0);
    }

    static void addMedicine() {
        System.out.print("Mã thuốc: ");
        String id = sc.nextLine();

        for (Medicine m : cart) {
            if (m.getDrugId().equals(id)) {
                System.out.print("Nhập số lượng thêm: ");
                int qty = sc.nextInt();
                sc.nextLine();
                m.setQuantity(m.getQuantity() + qty);
                System.out.println("Đã cộng dồn số lượng.");
                return;
            }
        }

        System.out.print("Tên thuốc: ");
        String name = sc.nextLine();
        System.out.print("Đơn giá: ");
        double price = sc.nextDouble();
        System.out.print("Số lượng: ");
        int qty = sc.nextInt();
        sc.nextLine();

        cart.add(new Medicine(id, name, price, qty));
        System.out.println("Đã thêm thuốc.");
    }

    static void updateQuantity() {
        System.out.print("Nhập mã thuốc: ");
        String id = sc.nextLine();

        for (Medicine m : cart) {
            if (m.getDrugId().equals(id)) {
                System.out.print("Nhập số lượng mới: ");
                int qty = sc.nextInt();
                sc.nextLine();

                if (qty == 0) {
                    cart.remove(m);
                    System.out.println("Đã xóa thuốc.");
                } else {
                    m.setQuantity(qty);
                    System.out.println("Cập nhật thành công.");
                }
                return;
            }
        }
        System.out.println("Không tìm thấy thuốc!");
    }

    static void removeMedicine() {
        System.out.print("Nhập mã thuốc cần xóa: ");
        String id = sc.nextLine();

        boolean removed = cart.removeIf(m -> m.getDrugId().equals(id));

        if (removed)
            System.out.println("Đã xóa thuốc.");
        else
            System.out.println("ID không tồn tại!");
    }

    static void printInvoice() {
        if (cart.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }

        double total = 0;

        System.out.println("\n--- HÓA ĐƠN ---");
        System.out.printf("%-10s %-15s %-10s %-10s %-10s\n",
                "ID", "Tên", "Giá", "SL", "Thành tiền");

        for (Medicine m : cart) {
            System.out.println(m);
            total += m.getTotal();
        }

        System.out.println("TỔNG TIỀN: " + total + " VNĐ");

        cart.clear();
    }

    static void findCheapMedicine() {
        for (Medicine m : cart) {
            if (m.getUnitPrice() < 50000) {
                System.out.println(m);
            }
        }
    }
}