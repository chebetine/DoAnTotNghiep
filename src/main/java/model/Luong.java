package model;

public class Luong {
	DanhSachL danhSachL;
	DanhSachNV danhSachNV;
	DanhSachCC danhSachCC;
	DanhSachCV danhSachCV;
	DanhSachPB danhSachPB;
	public Luong(DanhSachL danhSachL, DanhSachNV danhSachNV, DanhSachCC danhSachCC, DanhSachCV danhSachCV,
			DanhSachPB danhSachPB) {
		super();
		this.danhSachL = danhSachL;
		this.danhSachNV = danhSachNV;
		this.danhSachCC = danhSachCC;
		this.danhSachCV = danhSachCV;
		this.danhSachPB = danhSachPB;
	}
	public DanhSachL getDanhSachL() {
		return danhSachL;
	}
	public void setDanhSachL(DanhSachL danhSachL) {
		this.danhSachL = danhSachL;
	}
	public DanhSachNV getDanhSachNV() {
		return danhSachNV;
	}
	public void setDanhSachNV(DanhSachNV danhSachNV) {
		this.danhSachNV = danhSachNV;
	}
	public DanhSachCC getDanhSachCC() {
		return danhSachCC;
	}
	public void setDanhSachCC(DanhSachCC danhSachCC) {
		this.danhSachCC = danhSachCC;
	}
	public DanhSachCV getDanhSachCV() {
		return danhSachCV;
	}
	public void setDanhSachCV(DanhSachCV danhSachCV) {
		this.danhSachCV = danhSachCV;
	}
	public DanhSachPB getDanhSachPB() {
		return danhSachPB;
	}
	public void setDanhSachPB(DanhSachPB danhSachPB) {
		this.danhSachPB = danhSachPB;
	}
	
	
	
}