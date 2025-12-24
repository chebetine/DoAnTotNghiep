package model;

public class ChamCongNV {
	private NhaVienPhongBan nhanVienPB;
	private DanhSachCC chamCong;
	public ChamCongNV(NhaVienPhongBan nhanVienPB, DanhSachCC chamCong) {
		super();
		this.nhanVienPB = nhanVienPB;
		this.chamCong = chamCong;
	}
	public NhaVienPhongBan getNhanVienPB() {
		return nhanVienPB;
	}
	public void setNhanVienPB(NhaVienPhongBan nhanVienPB) {
		this.nhanVienPB = nhanVienPB;
	}
	public DanhSachCC getChamCong() {
		return chamCong;
	}
	public void setChamCong(DanhSachCC chamCong) {
		this.chamCong = chamCong;
	}
	@Override
	public String toString() {
		return "ChamCongNV [nhanVienPB=" + nhanVienPB + ", chamCong=" + chamCong + "]";
	}
}
