package sof3041;

public class MangUtil {
    public static final int MIN = 1;
    public static final int MAX = 1000;
    public static long tinhTong(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        long tong = 0;
        for (int x : arr) {
            if (x < MIN || x > MAX) {
                throw new IllegalArgumentException("Phần tử phải từ 1 đến 1000: " + x);
            }
            tong += x;
        }
        return tong;
    }
}
