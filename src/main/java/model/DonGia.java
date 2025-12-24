package model;


public class DonGia {
	DanhSachCV danhSachCV;
	LuongCoBan luongCoBan;
	public DonGia(DanhSachCV danhSachCV, LuongCoBan luongCoBan) {
		super();
		this.danhSachCV = danhSachCV;
		this.luongCoBan = luongCoBan;
	}
	public DanhSachCV getDanhSachCV() {
		return danhSachCV;
	}
	public void setDanhSachCV(DanhSachCV danhSachCV) {
		this.danhSachCV = danhSachCV;
	}
	public LuongCoBan getLuongCoBan() {
		return luongCoBan;
	}
	public void setLuongCoBan(LuongCoBan luongCoBan) {
		this.luongCoBan = luongCoBan;
	}
	@Override
	public String toString() {
		return "DonGia [danhSachCV=" + danhSachCV + ", luongCoBan=" + luongCoBan + "]";
	}
	
}
