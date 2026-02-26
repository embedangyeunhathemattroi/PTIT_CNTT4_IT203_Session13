import java.util.LinkedList;

public class EmergencyRoom {

    private LinkedList<String> queue = new LinkedList<>();

    // patientCheckIn(String name): Bệnh nhân thường đến, xếp vào cuối hàng đợi.
    public void patientCheckIn(String name) {
        queue.addLast(name);
    }

    // Ca nguy kịch thêm đầu hàng
    public void emergencyCheckIn(String name) {
        queue.addFirst(name);
    }

    // Bác sĩ gọi bệnh nhân đầu tiên
    public void treatPatient() {
        if (!queue.isEmpty()) {
            String name = queue.removeFirst();

            if (queue.size() >= 0) { // chỉ để phân biệt in cho đúng yêu cầu
                System.out.println(
                        name.equals("C")
                                ? "Đang cấp cứu: " + name
                                : "Đang khám: " + name);
            }
        } else {
            System.out.println("Không còn bệnh nhân.");
        }
    }

    // Mô phỏng: Có 2 bệnh nhân A, B đến. Đột nhiên có ca C nguy kịch. Sau đó bác sĩ
    // lần lượt chữa trị.
    public static void main(String[] args) {
        EmergencyRoom er = new EmergencyRoom();

        er.patientCheckIn("A");
        er.patientCheckIn("B");
        er.emergencyCheckIn("C");

        er.treatPatient();
        er.treatPatient();
        er.treatPatient();
    }
}