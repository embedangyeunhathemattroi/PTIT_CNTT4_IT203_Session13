import java.util.Scanner;
import java.util.ArrayList;
import java.util.Iterator;

public class LocThanNhietBenhNhanB1 {
    public static void main(String[] args) {
        ArrayList<Double> nhietDo = new ArrayList<>();
        nhietDo.add(36.5);
        nhietDo.add(40.2);
        nhietDo.add(37.0);
        nhietDo.add(12.5);
        nhietDo.add(39.8);
        nhietDo.add(99.9);
        nhietDo.add(36.8);

        System.out.println("Danh sach ban dau" + nhietDo);
        // Sử dụng Iterator để duyệt danh sách và xóa bỏ các giá trị không hợp lệ
        Iterator<Double> iterator = nhietDo.iterator();
        while (iterator.hasNext()) {
            double temp = iterator.next();
            if (temp < 34.0 || temp > 42.0) {
                iterator.remove();

            }

        }
        System.out.println("Danh sach sau khi loc" + nhietDo);

        // tinh nhiet do trung binh
        double sum = 0;
        for (double temp : nhietDo) {
            sum += temp;
        }
        double averages = sum / nhietDo.size();
        System.out.printf("Nhiet do trung binh : $.2f", averages);

    }

}