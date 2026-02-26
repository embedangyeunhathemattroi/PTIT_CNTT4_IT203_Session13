import java.util.*;

public class MainB3 {
    // Tìm và trả về một List<T> mới chứa các bệnh nhân khám ở cả hai khoa (xuất
    // hiện ở cả 2 danh sách) để bệnh viện áp dụng chương trình ưu đãi.

    public static <T> List<T> findCommonPatients(List<T> a, List<T> b) {
        List<T> result = new ArrayList<>();
        for (T item : a) {
            if (b.contains(item) && !result.contains(item)) {
                result.add(item);

            }
        }
        return result;

    }
// /Viết hàm main kiểm thử với 2 trường hợp:
    public static void main(String[] args) {
        System.out.println(findCommonPatients(
                Arrays.asList(101, 102, 105),
                Arrays.asList(102, 105, 108)));

        System.out.println(
                findCommonPatients(
                        Arrays.asList("DN01", "DN02", "DN03"),
                        Arrays.asList("DN02", "DN04")));
    }

}
