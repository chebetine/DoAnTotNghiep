package model;

import java.sql.Date;
import java.sql.Time;

public class DiemDanh {
    private int MaDD;
    private int MaNV;
    private Date NgayDiemDanh;
    private String Loai;
    private Time GioDiemDanh;
    private String ViTriIP;
    private String TrangThaiIP;

    public DiemDanh() {}

    public DiemDanh(int maDD, int maNV, Date ngayDiemDanh, String loai, Time gioDiemDanh, String viTriIP, String trangThaiIP) {
        this.MaDD = maDD;
        this.MaNV = maNV;
        this.NgayDiemDanh = ngayDiemDanh;
        this.Loai = loai;
        this.GioDiemDanh = gioDiemDanh;
        this.ViTriIP = viTriIP;
        this.TrangThaiIP = trangThaiIP;
    }

    public int getMaDD() { return MaDD; }
    public void setMaDD(int maDD) { MaDD = maDD; }

    public int getMaNV() { return MaNV; }
    public void setMaNV(int maNV) { MaNV = maNV; }

    public Date getNgayDiemDanh() { return NgayDiemDanh; }
    public void setNgayDiemDanh(Date ngayDiemDanh) { NgayDiemDanh = ngayDiemDanh; }

    public String getLoai() { return Loai; }
    public void setLoai(String loai) { Loai = loai; }

    public Time getGioDiemDanh() { return GioDiemDanh; }
    public void setGioDiemDanh(Time gioDiemDanh) { GioDiemDanh = gioDiemDanh; }

    public String getViTriIP() { return ViTriIP; }
    public void setViTriIP(String viTriIP) { ViTriIP = viTriIP; }

    public String getTrangThaiIP() { return TrangThaiIP; }
    public void setTrangThaiIP(String trangThaiIP) { TrangThaiIP = trangThaiIP; }

    @Override
    public String toString() {
        return "DiemDanh [MaDD=" + MaDD + ", MaNV=" + MaNV + ", NgayDiemDanh=" + NgayDiemDanh +
               ", Loai=" + Loai + ", GioDiemDanh=" + GioDiemDanh + ", ViTriIP=" + ViTriIP +
               ", TrangThaiIP=" + TrangThaiIP + "]";
    }
}
