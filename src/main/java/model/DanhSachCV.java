package model;

public class DanhSachCV {
	private int MaCV;
	private String TenCV;
	private String MoTa;
	public DanhSachCV(int maCV, String tenCV, String moTa) {
		super();
		MaCV = maCV;
		TenCV = tenCV;
		MoTa = moTa;
	}
	public int getMaCV() {
		return MaCV;
	}
	public void setMaCV(int maCV) {
		MaCV = maCV;
	}
	public String getTenCV() {
		return TenCV;
	}
	public void setTenCV(String tenCV) {
		TenCV = tenCV;
	}
	public String getMoTa() {
		return MoTa;
	}
	public void setMoTa(String moTa) {
		MoTa = moTa;
	}
	@Override
	public String toString() {
		return "DanhSachCV [MaCV=" + MaCV + ", TenCV=" + TenCV + ", MoTa=" + MoTa + "]";
	}
	
}
