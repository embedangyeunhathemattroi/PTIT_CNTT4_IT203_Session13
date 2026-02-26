package HeTHongQuanLyHoSoB5;

import java.util.*;

public class main {
    static List<Patient> patients = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;
        do {
            System.out.println("\n QUẢN LÝ BỆNH NHÂN ");
            System.out.println("1. Tiếp nhận bệnh nhân");
            System.out.println("2. Cập nhật chẩn đoán");
            System.out.println("3. Xuất viện");
            System.out.println("4. Sắp xếp danh sách");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    updateDiagnosis();
                    break;
                case 3:
                    removePatient();
                    break;
                case 4:
                    sortPatients();
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 0);
    }

    static void addPatient() {
        System.out.print("ID: ");
        String id = sc.nextLine();

        for (Patient p : patients) {
            if (p.getId().equals(id)) {
                System.out.println("ID đã tồn tại!");
                return;
            }
        }

        System.out.print("Họ tên: ");
        String name = sc.nextLine();
        System.out.print("Tuổi: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Chẩn đoán: ");
        String diagnosis = sc.nextLine();

        patients.add(new Patient(id, name, age, diagnosis));
        System.out.println("Đã thêm bệnh nhân.");
    }

    static void updateDiagnosis() {
        System.out.print("Nhập ID cần cập nhật: ");
        String id = sc.nextLine();

        for (Patient p : patients) {
            if (p.getId().equals(id)) {
                System.out.print("Chẩn đoán mới: ");
                p.setDiagnosis(sc.nextLine());
                System.out.println("Cập nhật thành công.");
                return;
            }
        }

        System.out.println("Không tìm thấy bệnh nhân.");
    }

    static void removePatient() {
        System.out.print("Nhập ID cần xuất viện: ");
        String id = sc.nextLine();

        Iterator<Patient> it = patients.iterator();
        while (it.hasNext()) {
            if (it.next().getId().equals(id)) {
                it.remove();
                System.out.println("Đã xuất viện.");
                return;
            }
        }

        System.out.println("Không tìm thấy bệnh nhân.");
    }

    static void sortPatients() {
        patients.sort(
                Comparator.comparingInt(Patient::getAge).reversed()
                        .thenComparing(Patient::getFullName));

        System.out.println("Danh sách sau khi sắp xếp:");
        for (Patient p : patients) {
            System.out.println(p);
        }
    }
}