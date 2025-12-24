package model;

public class Admin {
	private int MaNV;
	private int TaiKhoan;
	private String MatKhau;
	private int QuyenTC;
	private String HoTenNV;
	public Admin(int maNV, int taiKhoan, String matKhau, int quyenTC, String hoTenNV) {
		super();
		MaNV = maNV;
		TaiKhoan = taiKhoan;
		MatKhau = matKhau;
		QuyenTC = quyenTC;
		HoTenNV = hoTenNV;
	}
	public int getMaNV() {
		return MaNV;
	}
	public void setMaNV(int maNV) {
		MaNV = maNV;
	}
	public int getTaiKhoan() {
		return TaiKhoan;
	}
	public void setTaiKhoan(int taiKhoan) {
		TaiKhoan = taiKhoan;
	}
	public String getMatKhau() {
		return MatKhau;
	}
	public void setMatKhau(String matKhau) {
		MatKhau = matKhau;
	}
	public int getQuyenTC() {
		return QuyenTC;
	}
	public void setQuyenTC(int quyenTC) {
		QuyenTC = quyenTC;
	}
	public String getHoTenNV() {
		return HoTenNV;
	}
	public void setHoTenNV(String hoTenNV) {
		HoTenNV = hoTenNV;
	}
	@Override
	public String toString() {
		return "Admin [MaNV=" + MaNV + ", TaiKhoan=" + TaiKhoan + ", MatKhau=" + MatKhau + ", QuyenTC=" + QuyenTC
				+ ", HoTenNV=" + HoTenNV + "]";
	}
}
