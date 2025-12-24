package model;

public class XepLoai {
	private int MaXL;
	private int MaCC;
	private int HieuSuat;
	private int ThaiDo;
	private int KyNang;
	private String XepLoai;
	
	
	public XepLoai(int maXL, int maCC, int hieuSuat, int thaiDo, int kyNang, String xepLoai) {
		super();
		MaXL = maXL;
		MaCC = maCC;
		HieuSuat = hieuSuat;
		ThaiDo = thaiDo;
		KyNang = kyNang;
		XepLoai = xepLoai;
	}


	public int getMaXL() {
		return MaXL;
	}


	public void setMaXL(int maXL) {
		MaXL = maXL;
	}


	public int getMaCC() {
		return MaCC;
	}


	public void setMaCC(int maCC) {
		MaCC = maCC;
	}


	public int getHieuSuat() {
		return HieuSuat;
	}


	public void setHieuSuat(int hieuSuat) {
		HieuSuat = hieuSuat;
	}


	public int getThaiDo() {
		return ThaiDo;
	}


	public void setThaiDo(int thaiDo) {
		ThaiDo = thaiDo;
	}


	public int getKyNang() {
		return KyNang;
	}


	public void setKyNang(int kyNang) {
		KyNang = kyNang;
	}


	public String getXepLoai() {
		return XepLoai;
	}


	public void setXepLoai(String xepLoai) {
		XepLoai = xepLoai;
	}


	@Override
	public String toString() {
		return "XepLoai [MaXL=" + MaXL + ", MaCC=" + MaCC + ", HieuSuat=" + HieuSuat + ", ThaiDo=" + ThaiDo
				+ ", KyNang=" + KyNang + ", XepLoai=" + XepLoai + "]";
	}
	
	
}
