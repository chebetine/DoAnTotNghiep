package model;

public class DanhSachNV {
	private int MaNV;
	private String MatKhau;
	private String HoTenNV;
	private String NgaySinh;
	private String GioiTinh;
	private String DiaChi;
	private String SoDT;
	private String Email;
	private int MaPB;
	private int MaCV;
	private int QuyenTC;
	public DanhSachNV() {
		
	}
	public DanhSachNV(int maNV, String matKhau, String hoTenNV, String ngaySinh, String gioiTinh, String diaChi,
			String soDT, String email, int maPB, int maCV, int quyenTC) {
		super();
		MaNV = maNV;
		MatKhau = matKhau;
		HoTenNV = hoTenNV;
		NgaySinh = ngaySinh;
		GioiTinh = gioiTinh;
		DiaChi = diaChi;
		SoDT = soDT;
		Email = email;
		MaPB = maPB;
		MaCV = maCV;
		QuyenTC = quyenTC;
	}
	public int getMaNV() {
		return MaNV;
	}
	public void setMaNV(int maNV) {
		MaNV = maNV;
	}
	public String getMatKhau() {
		return MatKhau;
	}
	public void setMatKhau(String matKhau) {
		MatKhau = matKhau;
	}
	public String getHoTenNV() {
		return HoTenNV;
	}
	public void setHoTenNV(String hoTenNV) {
		HoTenNV = hoTenNV;
	}
	public String getNgaySinh() {
		return NgaySinh;
	}
	public void setNgaySinh(String ngaySinh) {
		NgaySinh = ngaySinh;
	}
	public String getGioiTinh() {
		return GioiTinh;
	}
	public void setGioiTinh(String gioiTinh) {
		GioiTinh = gioiTinh;
	}
	public String getDiaChi() {
		return DiaChi;
	}
	public void setDiaChi(String diaChi) {
		DiaChi = diaChi;
	}
	public String getSoDT() {
		return SoDT;
	}
	public void setSoDT(String soDT) {
		SoDT = soDT;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public int getMaPB() {
		return MaPB;
	}
	public void setMaPB(int maPB) {
		MaPB = maPB;
	}
	public int getMaCV() {
		return MaCV;
	}
	public void setMaCV(int maCV) {
		MaCV = maCV;
	}
	public int getQuyenTC() {
		return QuyenTC;
	}
	public void setQuyenTC(int quyenTC) {
		QuyenTC = quyenTC;
	}
	@Override
	public String toString() {
		return "DanhSachNV [MaNV=" + MaNV + ", MatKhau=" + MatKhau + ", HoTenNV=" + HoTenNV + ", NgaySinh=" + NgaySinh
				+ ", GioiTinh=" + GioiTinh + ", DiaChi=" + DiaChi + ", SoDT=" + SoDT + ", Email=" + Email + ", MaPB="
				+ MaPB + ", MaCV=" + MaCV + ", QuyenTC=" + QuyenTC + "]";
	}
	
}



