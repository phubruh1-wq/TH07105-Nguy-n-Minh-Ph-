package sof3041;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private final List<SinhVien> danhSach = new ArrayList<>();

    public void them(SinhVien sv) {
        danhSach.add(sv);
    }

    public List<SinhVien> layTatCa() {
        return danhSach;
    }

    public SinhVien timTheoMa(String maSV) {
        for (SinhVien s : danhSach) {
            if (s.getMaSV() != null && s.getMaSV().equals(maSV)) {
                return s;
            }
        }
        return null;
    }

    public void validate(SinhVien sv) {
        if (sv == null) {
            throw new IllegalArgumentException("Sinh viên không được null");
        }
        if (isBlank(sv.getMaSV())) {
            throw new IllegalArgumentException("Mã SV không được để trống");
        }
        if (isBlank(sv.getTen())) {
            throw new IllegalArgumentException("Tên không được để trống");
        }
        if (isBlank(sv.getChuyenNganh())) {
            throw new IllegalArgumentException("Chuyên ngành không được để trống");
        }
        if (sv.getDiemTrungBinh() < 0f || sv.getDiemTrungBinh() > 10f) {
            throw new IllegalArgumentException("Điểm trung bình phải từ 0 đến 10");
        }
    }

    public boolean sua(SinhVien moi) {
        validate(moi);
        SinhVien cu = timTheoMa(moi.getMaSV());
        if (cu == null) {
            return false;
        }
        cu.setTen(moi.getTen());
        cu.setTuoi(moi.getTuoi());
        cu.setDiemTrungBinh(moi.getDiemTrungBinh());
        cu.setKyHoc(moi.getKyHoc());
        cu.setChuyenNganh(moi.getChuyenNganh());
        return true;
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
