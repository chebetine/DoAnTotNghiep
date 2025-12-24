package model;

public class DanhSachNVCC {
	private DanhSachNV danhSachNV;
	private DanhSachPB danhSachPB;
	private DanhSachCV danhSachCV;
	private DanhSachCC danhSachCC;
	
	public DanhSachNVCC(DanhSachNV danhSachNV, DanhSachPB danhSachPB, DanhSachCV danhSachCV, DanhSachCC danhSachCC) {
		super();
		this.danhSachNV = danhSachNV;
		this.danhSachPB = danhSachPB;
		this.danhSachCV = danhSachCV;
		this.danhSachCC = danhSachCC;
	}
	
	public DanhSachNV getDanhSachNV() {
		return danhSachNV;
	}
	public void setDanhSachNV(DanhSachNV danhSachNV) {
		this.danhSachNV = danhSachNV;
	}
	public DanhSachPB getDanhSachPB() {
		return danhSachPB;
	}
	public void setDanhSachPB(DanhSachPB danhSachPB) {
		this.danhSachPB = danhSachPB;
	}
	public DanhSachCV getDanhSachCV() {
		return danhSachCV;
	}
	public void setDanhSachCV(DanhSachCV danhSachCV) {
		this.danhSachCV = danhSachCV;
	}
	public DanhSachCC getDanhSachCC() {
		return danhSachCC;
	}
	public void setDanhSachCC(DanhSachCC danhSachCC) {
		this.danhSachCC = danhSachCC;
	}

	@Override
	public String toString() {
		return "DanhSachNVCC [danhSachNV=" + danhSachNV + ", danhSachPB=" + danhSachPB + ", danhSachCV=" + danhSachCV
				+ ", danhSachCC=" + danhSachCC + "]";
	}
	
}
