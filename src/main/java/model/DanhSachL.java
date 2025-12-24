package model;

import java.math.BigDecimal;

public class DanhSachL {
    private int MaL;
    private int MaCC;
    private BigDecimal LuongCoBan;
    private BigDecimal LuongLamThem;
    private BigDecimal PhuCap;
    private BigDecimal KhauTru;
    private BigDecimal LuongNet;
    private String TrangThai;

    
    
    public DanhSachL(int maL, int maCC, BigDecimal luongCoBan, BigDecimal luongLamThem, BigDecimal phuCap,
			BigDecimal khauTru, BigDecimal luongNet, String trangThai) {
		super();
		MaL = maL;
		MaCC = maCC;
		LuongCoBan = luongCoBan;
		LuongLamThem = luongLamThem;
		PhuCap = phuCap;
		KhauTru = khauTru;
		LuongNet = luongNet;
		TrangThai = trangThai;
	}
	
	public int getMaL() {
		return MaL;
	}

	public void setMaL(int maL) {
		MaL = maL;
	}

	public int getMaCC() {
		return MaCC;
	}

	public void setMaCC(int maCC) {
		MaCC = maCC;
	}

	public BigDecimal getLuongCoBan() {
		return LuongCoBan;
	}

	public void setLuongCoBan(BigDecimal luongCoBan) {
		LuongCoBan = luongCoBan;
	}

	public BigDecimal getLuongLamThem() {
		return LuongLamThem;
	}

	public void setLuongLamThem(BigDecimal luongLamThem) {
		LuongLamThem = luongLamThem;
	}

	public BigDecimal getPhuCap() {
		return PhuCap;
	}

	public void setPhuCap(BigDecimal phuCap) {
		PhuCap = phuCap;
	}

	public BigDecimal getKhauTru() {
		return KhauTru;
	}

	public void setKhauTru(BigDecimal khauTru) {
		KhauTru = khauTru;
	}

	public BigDecimal getLuongNet() {
		return LuongNet;
	}

	public void setLuongNet(BigDecimal luongNet) {
		LuongNet = luongNet;
	}

	public String getTrangThai() {
		return TrangThai;
	}

	public void setTrangThai(String trangThai) {
		TrangThai = trangThai;
	}

	@Override
    public String toString() {
        return "DanhSachL [MaL=" + MaL + ", MaCC=" + MaCC + ", LuongCoBan=" + LuongCoBan +
               ", LuongLamThem=" + LuongLamThem + ", PhuCap=" + PhuCap + ", KhauTru=" + KhauTru +
               ", LuongNet=" + LuongNet + ", TrangThai=" + TrangThai + "]";
    }
}
