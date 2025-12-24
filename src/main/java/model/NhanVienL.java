package model;

public class NhanVienL {
	private NhanVienXL nhanVienXL;
	private DanhSachL danhSachL;
	public NhanVienL(NhanVienXL nhanVienXL, DanhSachL danhSachL) {
		super();
		this.nhanVienXL = nhanVienXL;
		this.danhSachL = danhSachL;
	}
	public NhanVienXL getNhanVienXL() {
		return nhanVienXL;
	}
	public void setNhanVienXL(NhanVienXL nhanVienXL) {
		this.nhanVienXL = nhanVienXL;
	}
	public DanhSachL getDanhSachL() {
		return danhSachL;
	}
	public void setDanhSachL(DanhSachL danhSachL) {
		this.danhSachL = danhSachL;
	}
	@Override
	public String toString() {
		return "NhanVienL [nhanVienXL=" + nhanVienXL + ", danhSachL=" + danhSachL + "]";
	}
	
}
