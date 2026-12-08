package sof3041;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class SinhVienServiceTest {

    private SinhVienService service;

    @BeforeEach
    void setUp() {
        service = new SinhVienService();
        service.them(new SinhVien("PH001", "Nguyen Van A", 20, 7.0f, 3, "Phat trien phan mem"));
    }

    private SinhVien svVoiDiem(float diem) {
        return new SinhVien("PH001", "Nguyen Van B", 21, diem, 4, "Ung dung phan mem");
    }

    // ===== SỬA - chức năng cơ bản (1 điểm) =====
    @Test
    void sua_thanhCong_capNhatDuThongTin() {
        assertTrue(service.sua(svVoiDiem(8.5f)));
        SinhVien kq = service.timTheoMa("PH001");
        assertEquals("Nguyen Van B", kq.getTen());
        assertEquals(21, kq.getTuoi());
        assertEquals(8.5f, kq.getDiemTrungBinh(), 0.0001f);
        assertEquals(4, kq.getKyHoc());
        assertEquals("Ung dung phan mem", kq.getChuyenNganh());
    }

    @Test
    void sua_khongTonTaiMaSV_traVeFalse() {
        SinhVien sv = new SinhVien("PH999", "X", 20, 5f, 1, "IT");
        assertFalse(service.sua(sv));
    }

    // ===== SỬA - kỹ thuật biên điểm [0..10] (2 điểm) =====
    @ParameterizedTest
    @ValueSource(floats = {0f, 0.1f, 9.9f, 10f})
    void sua_bien_diemHopLe(float diem) {
        assertTrue(service.sua(svVoiDiem(diem)));
        assertEquals(diem, service.timTheoMa("PH001").getDiemTrungBinh(), 0.0001f);
    }

    @ParameterizedTest
    @ValueSource(floats = {-0.1f, 10.1f})
    void sua_bien_diemKhongHopLe(float diem) {
        assertThrows(IllegalArgumentException.class, () -> service.sua(svVoiDiem(diem)));
        // dữ liệu cũ không bị thay đổi
        assertEquals(7.0f, service.timTheoMa("PH001").getDiemTrungBinh(), 0.0001f);
    }

    // ===== SỬA - phân vùng tương đương =====
    @Test
    void sua_phanVung_hopLe() {
        assertTrue(service.sua(svVoiDiem(5f)));
    }

    @Test
    void sua_phanVung_nhoHon0() {
        assertThrows(IllegalArgumentException.class, () -> service.sua(svVoiDiem(-5f)));
    }

    @Test
    void sua_phanVung_lonHon10() {
        assertThrows(IllegalArgumentException.class, () -> service.sua(svVoiDiem(15f)));
    }

    // ===== VALIDATE: các trường không được để trống (1 điểm) =====
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void validate_maSVTrong(String ma) {
        SinhVien sv = new SinhVien(ma, "Ten", 20, 5f, 1, "IT");
        assertThrows(IllegalArgumentException.class, () -> service.validate(sv));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void validate_tenTrong(String ten) {
        SinhVien sv = new SinhVien("PH001", ten, 20, 5f, 1, "IT");
        assertThrows(IllegalArgumentException.class, () -> service.validate(sv));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void validate_chuyenNganhTrong(String cn) {
        SinhVien sv = new SinhVien("PH001", "Ten", 20, 5f, 1, cn);
        assertThrows(IllegalArgumentException.class, () -> service.validate(sv));
    }

    @Test
    void validate_duLieuHopLe_khongNemLoi() {
        assertDoesNotThrow(() -> service.validate(new SinhVien("PH002", "Ten", 20, 5f, 1, "IT")));
    }

    @Test
    void sua_svNull_nemLoi() {
        assertThrows(IllegalArgumentException.class, () -> service.sua(null));
    }
}
