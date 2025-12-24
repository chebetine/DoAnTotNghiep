package model;

public class NhaVienPhongBan {
    private DanhSachNV nhanVien;
    private DanhSachPB phongBan;
    private DanhSachCV chucVu;

    public NhaVienPhongBan(DanhSachNV nhanVien, DanhSachPB phongBan, DanhSachCV chucVu) {
        this.nhanVien = nhanVien;
        this.phongBan = phongBan;
        this.chucVu = chucVu;
    }

    public DanhSachNV getNhanVien() {
        return nhanVien;
    }

    public DanhSachPB getPhongBan() {
        return phongBan;
    }
    
    public DanhSachCV getChucVu() {
        return chucVu;
    }

	@Override
	public String toString() {
		return "NhaVienPhongBan [nhanVien=" + nhanVien + ", phongBan=" + phongBan + ", chucVu=" + chucVu +"]";
	}
}
