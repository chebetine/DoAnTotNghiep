package model;

public class HoSoLuuTru {
	private int MaHS;
	private int MaNV;
	private String HoTenNV;
	private String NgaySinh;
	private String GioiTinh;
	private String DiaChi;
	private String SoDT;
	private String Email;
	private String LyDo;
	public HoSoLuuTru(int maHS, int maNV, String hoTenNV, String ngaySinh, String gioiTinh, String diaChi, String soDT,
			String email, String lyDo) {
		super();
		MaHS = maHS;
		MaNV = maNV;
		HoTenNV = hoTenNV;
		NgaySinh = ngaySinh;
		GioiTinh = gioiTinh;
		DiaChi = diaChi;
		SoDT = soDT;
		Email = email;
		LyDo = lyDo;
	}
	public int getMaHS() {
		return MaHS;
	}
	public void setMaHS(int maHS) {
		MaHS = maHS;
	}
	public int getMaNV() {
		return MaNV;
	}
	public void setMaNV(int maNV) {
		MaNV = maNV;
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
	public String getLyDo() {
		return LyDo;
	}
	public void setLyDo(String lyDo) {
		LyDo = lyDo;
	}
	@Override
	public String toString() {
		return "HoSoLuuTru [MaHS=" + MaHS + ", MaNV=" + MaNV + ", HoTenNV=" + HoTenNV + ", NgaySinh=" + NgaySinh
				+ ", GioiTinh=" + GioiTinh + ", DiaChi=" + DiaChi + ", SoDT=" + SoDT + ", Email=" + Email + ", LyDo="
				+ LyDo + "]";
	}
}
