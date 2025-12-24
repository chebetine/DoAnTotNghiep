package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.ChamCongNV;
import model.DanhSachCC;
import model.DanhSachCV;
import model.DanhSachNV;
import model.DanhSachNVCC;
import model.DanhSachPB;
import model.NhaVienPhongBan;

public class DanhSachCCDAO extends KetNoi {
	public List<DanhSachNVCC> getDanhSachNVCCAll(int maPB, int thang, int nam){
	    List<DanhSachNVCC> list = new ArrayList<>();
	    String sql = "SELECT * FROM tblnhanvien nv "
	            + "JOIN tblphongban pb ON pb.MaPB = nv.MaPB "
	            + "JOIN tblchucvu cv ON cv.MaCV = nv.MaCV "
	            + "JOIN tblchamcong cc ON cc.MaNV = nv.MaNV "
	            + "WHERE pb.MaPB = ? AND cc.Thang = ? AND cc.Nam = ?";

	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ps.setInt(2, thang);
	        ps.setInt(3, nam);

	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {

	            DanhSachNV n = new DanhSachNV(
	                rs.getInt("MaNV"),
	                rs.getString("MatKhau"),
	                rs.getString("HoTenNV"),
	                rs.getDate("NgaySinh").toString(),
	                rs.getString("GioiTinh"),
	                rs.getString("DiaChi"),
	                rs.getString("SoDT"),
	                rs.getString("Email"),
	                rs.getInt("MaPB"),
	                rs.getInt("MaCV"),
	                rs.getInt("QuyenTC")
	            );

	            DanhSachPB b = new DanhSachPB(
	                rs.getInt("MaPB"),
	                rs.getString("TenPB"),
	                rs.getString("NgayTao"),
	                rs.getInt("MaNV"),
	                rs.getString("HoTenNV"),
	                null
	            );

	            DanhSachCV c = new DanhSachCV(
	                rs.getInt("MaCV"),
	                rs.getString("TenCV"),
	                null
	            );

	            DanhSachCC cc = new DanhSachCC(
	                rs.getInt("MaCC"),
	                rs.getInt("MaNV"),
	                thang,
	                nam,
	                rs.getInt("SoBuoi"),
	                rs.getInt("SoBuoiDiMuon"),
	                rs.getInt("SoNgayTangCa")
	            );
	            DanhSachNVCC nvcc = new DanhSachNVCC(n, b, c, cc);
	            list.add(nvcc);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return list;
	}
	public List<ChamCongNV> tongHopChamCong(int maPB, int thang, int nam) {
	    List<ChamCongNV> list = new ArrayList<>();
	    String sql = "SELECT nv.MaNV, nv.HoTenNV, nv.MatKhau, nv.NgaySinh, nv.GioiTinh, nv.DiaChi, nv.SoDT, nv.Email, nv.MaPB, nv.MaCV, nv.QuyenTC, "
	               + "MONTH(dd.NgayDiemDanh) AS Thang, YEAR(dd.NgayDiemDanh) AS Nam, "
	               + "COUNT(CASE WHEN dd.Loai IN ('Sang', 'Chieu') THEN 1 END) AS SoBuoi, "
	               + "SUM(CASE WHEN (dd.Loai = 'Sang' AND dd.GioDiemDanh > '08:10:00') "
	               + "      OR (dd.Loai = 'Chieu' AND dd.GioDiemDanh > '13:10:00') "
	               + "THEN 1 ELSE 0 END) AS SoBuoiDiMuon, "
	               + "SUM(CASE WHEN dd.Loai = 'TangCa' THEN 1 ELSE 0 END) AS SoNgayTangCa "
	               + "FROM tbldiemdanh dd "
	               + "JOIN tblnhanvien nv ON nv.MaNV = dd.MaNV "
	               + "WHERE nv.MaPB = ? AND MONTH(dd.NgayDiemDanh) = ? AND YEAR(dd.NgayDiemDanh) = ? "
	               + "GROUP BY nv.MaNV, nv.HoTenNV, nv.MatKhau, nv.NgaySinh, nv.GioiTinh, nv.DiaChi, nv.SoDT, nv.Email, nv.MaPB, nv.MaCV, nv.QuyenTC, "
	               + "MONTH(dd.NgayDiemDanh), YEAR(dd.NgayDiemDanh)";

	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ps.setInt(2, thang);
	        ps.setInt(3, nam);

	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            // Tạo DanhSachNV
	            DanhSachNV nv = new DanhSachNV(
	                    rs.getInt("MaNV"),
	                    rs.getString("MatKhau"),
	                    rs.getString("HoTenNV"),
	                    rs.getDate("NgaySinh").toString(),
	                    rs.getString("GioiTinh"),
	                    rs.getString("DiaChi"),
	                    rs.getString("SoDT"),
	                    rs.getString("Email"),
	                    rs.getInt("MaPB"),
	                    rs.getInt("MaCV"),
	                    rs.getInt("QuyenTC")
	            );
	            DanhSachPB pb = new DanhSachPB(rs.getInt("MaPB"), "", null, 0, "", null);
	            DanhSachCV cv = new DanhSachCV(rs.getInt("MaCV"), "", null);
	            NhaVienPhongBan nvp = new NhaVienPhongBan(nv, pb, cv);
	            DanhSachCC cc = new DanhSachCC(
	                    0,
	                    rs.getInt("MaNV"),
	                    thang,
	                    nam,
	                    rs.getInt("SoBuoi"),
	                    rs.getInt("SoBuoiDiMuon"),
	                    rs.getInt("SoNgayTangCa")
	            );
	            ChamCongNV ccnv = new ChamCongNV(nvp, cc);
	            list.add(ccnv);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return list;
	}


	public boolean luuChamCong(DanhSachCC cc) {
	    String sql = "INSERT INTO tblchamcong (MaNV, Thang, Nam, SoBuoi, SoBuoiDiMuon, SoNgayTangCa) "
	               + "VALUES (?, ?, ?, ?, ?, ?)";

	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, cc.getMaNV());
	        ps.setInt(2, cc.getThang());
	        ps.setInt(3, cc.getNam());
	        ps.setInt(4, cc.getSoBuoi());
	        ps.setInt(5, cc.getSoBuoiDiMuon());
	        ps.setInt(6, cc.getSoNgayTangCa());

	        return ps.executeUpdate() > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	
	public boolean daTonTai(int maNV, int thang, int nam) {
	    String sql = "SELECT COUNT(*) FROM tblchamcong WHERE MaNV = ? AND Thang = ? AND Nam = ?";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maNV);
	        ps.setInt(2, thang);
	        ps.setInt(3, nam);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            return rs.getInt(1) > 0;
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}



}
