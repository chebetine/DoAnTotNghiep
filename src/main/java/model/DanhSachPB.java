package model;

public class DanhSachPB {
	private int MaPB;
	private String TenPB;
	private String NgayTao;
	private int MaNV;
	private String HoTenNV;
	private String MoTa;
	public DanhSachPB() {
		
	}
	public DanhSachPB(int maPB, String tenPB, String ngayTao, int maNV, String hoTenNV, String moTa) {
		super();
		MaPB = maPB;
		TenPB = tenPB;
		NgayTao = ngayTao;
		MaNV = maNV;
		HoTenNV = hoTenNV;
		MoTa = moTa;
	}
	public int getMaPB() {
		return MaPB;
	}
	public void setMaPB(int maPB) {
		MaPB = maPB;
	}
	public String getTenPB() {
		return TenPB;
	}
	public void setTenPB(String tenPB) {
		TenPB = tenPB;
	}
	public String getNgayTao() {
		return NgayTao;
	}
	public void setNgayTao(String ngayTao) {
		NgayTao = ngayTao;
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
	public String getMoTa() {
		return MoTa;
	}
	public void setMoTa(String moTa) {
		MoTa = moTa;
	}
	@Override
	public String toString() {
		return "DanhSachPB [MaPB=" + MaPB + ", TenPB=" + TenPB + ", NgayTao=" + NgayTao + ", MaNV=" + MaNV
				+ ", HoTenNV=" + HoTenNV + ", MoTa=" + MoTa + "]";
	}
}
