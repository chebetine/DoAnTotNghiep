package model;

public class DanhSachCC {
    private int maCC;
    private int maNV;
    private int thang;
    private int nam;
    private int soBuoi;
    private int soBuoiDiMuon; 
    private int soNgayTangCa;

    public DanhSachCC() { }

    public DanhSachCC(int maCC, int maNV, int thang, int nam, int soBuoi, int soBuoiDiMuon, int soNgayTangCa) {
        this.maCC = maCC;
        this.maNV = maNV;
        this.thang = thang;
        this.nam = nam;
        this.soBuoi = soBuoi;
        this.soBuoiDiMuon = soBuoiDiMuon;
        this.soNgayTangCa = soNgayTangCa;
    }

    public int getMaCC() {
        return maCC;
    }

    public void setMaCC(int maCC) {
        this.maCC = maCC;
    }

    public int getMaNV() {
        return maNV;
    }

    public void setMaNV(int maNV) {
        this.maNV = maNV;
    }

    public int getThang() {
        return thang;
    }

    public void setThang(int thang) {
        this.thang = thang;
    }

    public int getNam() {
        return nam;
    }

    public void setNam(int nam) {
        this.nam = nam;
    }

    public int getSoBuoi() {
        return soBuoi;
    }

    public void setSoBuoi(int soBuoi) {
        this.soBuoi = soBuoi;
    }

    public int getSoBuoiDiMuon() {
        return soBuoiDiMuon;
    }

    public void setSoBuoiDiMuon(int soBuoiDiMuon) {
        this.soBuoiDiMuon = soBuoiDiMuon;
    }

    public int getSoNgayTangCa() {
        return soNgayTangCa;
    }

    public void setSoNgayTangCa(int soNgayTangCa) {
        this.soNgayTangCa = soNgayTangCa;
    }

    @Override
    public String toString() {
        return "DanhSachCC [maCC=" + maCC + ", maNV=" + maNV + ", thang=" + thang + ", nam=" + nam
                + ", soBuoi=" + soBuoi + ", soBuoiDiMuon=" + soBuoiDiMuon + ", soNgayTangCa=" + soNgayTangCa + "]";
    }
}
