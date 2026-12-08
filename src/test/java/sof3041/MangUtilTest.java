package sof3041;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class MangUtilTest {

    // ===== Phân vùng tương đương: hợp lệ [1..1000], không hợp lệ <1, >1000 =====
    @Test
    void phanVung_hopLe_giaTriGiua() {
        assertEquals(1500, MangUtil.tinhTong(new int[]{500, 1000}));
        assertEquals(600, MangUtil.tinhTong(new int[]{100, 200, 300}));
    }

    @Test
    void phanVung_khongHopLe_nhoHon1() {
        assertThrows(IllegalArgumentException.class, () -> MangUtil.tinhTong(new int[]{-50, 10}));
    }

    @Test
    void phanVung_khongHopLe_lonHon1000() {
        assertThrows(IllegalArgumentException.class, () -> MangUtil.tinhTong(new int[]{5000, 10}));
    }

    // ===== Kỹ thuật biên =====
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 999, 1000})
    void bien_hopLe(int v) {
        assertEquals(v, MangUtil.tinhTong(new int[]{v}));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, 1001, 1002})
    void bien_khongHopLe(int v) {
        assertThrows(IllegalArgumentException.class, () -> MangUtil.tinhTong(new int[]{v}));
    }

    // ===== Trường hợp mảng đặc biệt =====
    @Test
    void mangRong_tongBang0() {
        assertEquals(0, MangUtil.tinhTong(new int[]{}));
    }

    @Test
    void mangNull_tongBang0() {
        assertEquals(0, MangUtil.tinhTong(null));
    }

    @Test
    void tongLonNhat_khongTran() {
        int[] arr = new int[100];
        java.util.Arrays.fill(arr, 1000);
        assertEquals(100_000L, MangUtil.tinhTong(arr));
    }
}
