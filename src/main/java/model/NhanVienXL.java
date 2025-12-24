package model;

public class NhanVienXL {
	private ChamCongNV chamCongNV;
	private DanhSachXL danhSachXL;
	public NhanVienXL(ChamCongNV chamCongNV, DanhSachXL danhSachXL) {
		super();
		this.chamCongNV = chamCongNV;
		this.danhSachXL = danhSachXL;
	}
	public ChamCongNV getChamCongNV() {
		return chamCongNV;
	}
	public void setChamCongNV(ChamCongNV chamCongNV) {
		this.chamCongNV = chamCongNV;
	}
	public DanhSachXL getDanhSachXL() {
		return danhSachXL;
	}
	public void setDanhSachXL(DanhSachXL danhSachXL) {
		this.danhSachXL = danhSachXL;
	}
	@Override
	public String toString() {
		return "NhanVienXL [chamCongNV=" + chamCongNV + ", danhSachXL=" + danhSachXL + "]";
	}
}
