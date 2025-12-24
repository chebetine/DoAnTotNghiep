package model;

import java.math.BigDecimal;

public class LuongCoBan {
    private int MaLCB;
    private int MaCV;
    private BigDecimal LuongMotBuoi;
    private BigDecimal LuongTangCaMotNgay;

    public LuongCoBan() {}

    public LuongCoBan(int maLCB, int maCV, BigDecimal luongMotBuoi, BigDecimal luongTangCaMotNgay) {
        this.MaLCB = maLCB;
        this.MaCV = maCV;
        this.LuongMotBuoi = luongMotBuoi;
        this.LuongTangCaMotNgay = luongTangCaMotNgay;
    }

    // Getter & Setter
    public int getMaLCB() { return MaLCB; }
    public void setMaLCB(int maLCB) { MaLCB = maLCB; }

    public int getMaCV() { return MaCV; }
    public void setMaCV(int maCV) { MaCV = maCV; }

    public BigDecimal getLuongMotBuoi() { return LuongMotBuoi; }
    public void setLuongMotBuoi(BigDecimal luongMotBuoi) { LuongMotBuoi = luongMotBuoi; }

    public BigDecimal getLuongTangCaMotNgay() { return LuongTangCaMotNgay; }
    public void setLuongTangCaMotNgay(BigDecimal luongTangCaMotNgay) { LuongTangCaMotNgay = luongTangCaMotNgay; }

    @Override
    public String toString() {
        return "LuongCoBan [MaLCB=" + MaLCB + ", MaCV=" + MaCV + ", LuongMotBuoi=" + LuongMotBuoi
                + ", LuongTangCaMotNgay=" + LuongTangCaMotNgay + "]";
    }
}
