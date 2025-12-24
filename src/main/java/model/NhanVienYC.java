package model;

public class NhanVienYC{
	private NhaVienPhongBan nhanVienPB;
	private DanhSachYC yeuCau;
	public NhanVienYC(NhaVienPhongBan nhanVienPB, DanhSachYC yeuCau) {
		super();
		this.nhanVienPB = nhanVienPB;
		this.yeuCau = yeuCau;
	}
	public NhaVienPhongBan getNhanVienPB() {
		return nhanVienPB;
	}
	public void setNhanVienPB(NhaVienPhongBan nhanVienPB) {
		this.nhanVienPB = nhanVienPB;
	}
	public DanhSachYC getYeuCau() {
		return yeuCau;
	}
	public void setYeuCau(DanhSachYC yeuCau) {
		this.yeuCau = yeuCau;
	}
	@Override
	public String toString() {
		return "NhanVienYC [nhanVienPB=" + nhanVienPB + ", yeuCau=" + yeuCau + "]";
	}
}
