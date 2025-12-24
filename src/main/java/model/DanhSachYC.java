package model;

public class DanhSachYC {
	private int MaYC;
	private int MaNV;
	private String LoaiYC;
	private String NgayYC;
	private String NgayBD;
	private String NgayKT;
	private String TrangThai;
	private String MoTa;
	private String PhanHoi;
	public DanhSachYC(int maYC, int maNV, String loaiYC, String ngayYC, String ngayBD, String ngayKT, String trangThai,
			String moTa, String phanHoi) {
		super();
		MaYC = maYC;
		MaNV = maNV;
		LoaiYC = loaiYC;
		NgayYC = ngayYC;
		NgayBD = ngayBD;
		NgayKT = ngayKT;
		TrangThai = trangThai;
		MoTa = moTa;
		PhanHoi = phanHoi;
	}
	public int getMaYC() {
		return MaYC;
	}
	public void setMaYC(int maYC) {
		MaYC = maYC;
	}
	public int getMaNV() {
		return MaNV;
	}
	public void setMaNV(int maNV) {
		MaNV = maNV;
	}
	public String getLoaiYC() {
		return LoaiYC;
	}
	public void setLoaiYC(String loaiYC) {
		LoaiYC = loaiYC;
	}
	public String getNgayYC() {
		return NgayYC;
	}
	public void setNgayYC(String ngayYC) {
		NgayYC = ngayYC;
	}
	public String getNgayBD() {
		return NgayBD;
	}
	public void setNgayBD(String ngayBD) {
		NgayBD = ngayBD;
	}
	public String getNgayKT() {
		return NgayKT;
	}
	public void setNgayKT(String ngayKT) {
		NgayKT = ngayKT;
	}
	public String getTrangThai() {
		return TrangThai;
	}
	public void setTrangThai(String trangThai) {
		TrangThai = trangThai;
	}
	public String getMoTa() {
		return MoTa;
	}
	public void setMoTa(String moTa) {
		MoTa = moTa;
	}
	public String getPhanHoi() {
		return PhanHoi;
	}
	public void setPhanHoi(String phanHoi) {
		PhanHoi = phanHoi;
	}
	@Override
	public String toString() {
		return "DanhSachYC [MaYC=" + MaYC + ", MaNV=" + MaNV + ", LoaiYC=" + LoaiYC + ", NgayYC=" + NgayYC + ", NgayBD="
				+ NgayBD + ", NgayKT=" + NgayKT + ", TrangThai=" + TrangThai + ", MoTa=" + MoTa + ", PhanHoi=" + PhanHoi
				+ "]";
	}
	
}
