package dal;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.DanhSachCC;
import model.DanhSachCV;
import model.DanhSachL;
import model.DanhSachNV;
import model.DanhSachPB;
import model.Luong;

public class LuongDAO extends KetNoi {
	public List<Luong> getDanhSachLAll(int MaPB, int Thang, int Nam) {
		List<Luong> list = new ArrayList<>();
		String sql = "Select * from tblluong l join tblchamcong cc on l.MaCC = cc.MaCC join tblnhanvien nv on cc.MaNV = nv.MaNV join tblchucvu cv on nv.MaCV = cv.MaCV join tblphongban pb on nv.MaPB = pb.MaPB where nv.MaPB = ? and cc.Thang = ? and cc.Nam =?";
		try {
			PreparedStatement ps = connection.prepareStatement(sql);
			ps.setInt(1, MaPB);
			ps.setInt(2, Thang);
			ps.setInt(3, Nam);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				int MaL, MaCC, MaNV, MaCV;
				BigDecimal LuongCoBan, LuongLamThem, PhuCap, KhauTru, LuongNet;
				String TrangThai, HoTenNV, TenCV, TenPB;
				MaL = rs.getInt("MaL");
				MaCC = rs.getInt("MaCC");
				MaNV = rs.getInt("MaNV");
				LuongCoBan = rs.getBigDecimal("LuongCoBan");
				LuongLamThem = rs.getBigDecimal("LuongLamThem");
				PhuCap = rs.getBigDecimal("PhuCap");
				KhauTru = rs.getBigDecimal("KhauTru");
				LuongNet = rs.getBigDecimal("LuongNet");
				TrangThai = rs.getString("TrangThai");
				HoTenNV = rs.getString("HoTenNV");
				MaCV = rs.getInt("MaCV");
				TenCV = rs.getString("TenCV");
				TenPB = rs.getString("TenPB");
				DanhSachL dsl = new DanhSachL(MaL, MaCC, LuongCoBan, LuongLamThem, PhuCap, KhauTru, LuongNet,
						TrangThai);
				DanhSachCC dscc = new DanhSachCC(MaCC, MaNV, Thang, Nam, 0, 0, 0);
				DanhSachNV dsnv = new DanhSachNV(MaNV, null, HoTenNV, null, null, null, null, null, 0, MaCV, 0);
				DanhSachCV dscv = new DanhSachCV(MaCV, TenCV, null);
				DanhSachPB dspb = new DanhSachPB(MaPB, TenPB, null, 0, null, null);
				Luong lng = new Luong(dsl, dsnv, dscc, dscv, dspb);
				list.add(lng);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public List<Luong> getTinhLuong(int MaPB, int Thang, int Nam) {
		List<Luong> list = new ArrayList<>();
		String sql = "Select *,(cc.SoBuoi * lcb.LuongMotBuoi) AS LuongCoBan,(cc.SoNgayTangCa * lcb.LuongTangCaMotNgay) AS LuongLamThem, (cc.SoBuoiNghi * 50000 + cc.SoBuoiDiMuon * 20000) AS KhauTru, ( (cc.SoBuoi * lcb.LuongMotBuoi)\r\n"
				+ "      + (cc.SoNgayTangCa * lcb.LuongTangCaMotNgay)\r\n"
				+ "      - (cc.SoBuoiNghi * 50000 + cc.SoBuoiDiMuon * 20000)\r\n"
				+ "    ) AS LuongNet from tblchamcong cc join tblnhanvien nv on cc.MaNV = nv.MaNV join tblchucvu cv on nv.MaCV = cv.MaCV join tblphongban pb on nv.MaPB = pb.MaPB join tblluongcoban lcb on lcb.MaCV = cv.MaCV where nv.MaPB = ? and cc.Thang = ? and cc.Nam =? ";
		try {
			PreparedStatement ps = connection.prepareStatement(sql);
			ps.setInt(1, MaPB);
			ps.setInt(2, Thang);
			ps.setInt(3, Nam);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				int MaCC, MaNV, MaCV, SoBuoi, SoBuoiDiMuon, SoNgayTangCa;
				BigDecimal LuongCoBan, LuongLamThem, PhuCap, KhauTru, LuongNet, LuongMotBuoi, LuongTangCaMotNgay;
				String TrangThai, HoTenNV, TenCV, TenPB;
				MaCC = rs.getInt("MaCC");
				SoBuoi = rs.getInt("SoBuoi");
				SoBuoiDiMuon = rs.getInt("SoBuoiDiMuon");
				SoNgayTangCa = rs.getInt("SoNgayTangCa");
				MaNV = rs.getInt("MaNV");
				LuongMotBuoi = rs.getBigDecimal("LuongMotBuoi");
				LuongTangCaMotNgay = rs.getBigDecimal("LuongTangCaMotNgay");
				LuongCoBan = rs.getBigDecimal("LuongCoBan");
				LuongLamThem = rs.getBigDecimal("LuongLamThem");
				PhuCap = BigDecimal.ZERO;
				KhauTru = rs.getBigDecimal("KhauTru");
				LuongNet = rs.getBigDecimal("LuongNet");
				TrangThai = "ChuaDuyet";
				HoTenNV = rs.getString("HoTenNV");
				MaCV = rs.getInt("MaCV");
				TenCV = rs.getString("TenCV");
				TenPB = rs.getString("TenPB");
				DanhSachL dsl = new DanhSachL(0, MaCC, LuongCoBan, LuongLamThem, PhuCap, KhauTru, LuongNet, TrangThai);
				DanhSachCC dscc = new DanhSachCC(MaCC, MaNV, Thang, Nam, SoBuoi, SoBuoiDiMuon, SoNgayTangCa);
				DanhSachNV dsnv = new DanhSachNV(MaNV, null, HoTenNV, null, null, null, null, null, 0, MaCV, 0);
				DanhSachCV dscv = new DanhSachCV(MaCV, TenCV, null);
				DanhSachPB dspb = new DanhSachPB(MaPB, TenPB, null, 0, null, null);
				Luong lng = new Luong(dsl, dsnv, dscc, dscv, dspb);
				list.add(lng);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public boolean insertLuong(int maCC, BigDecimal luongCoBan, BigDecimal luongLamThem, BigDecimal phuCap,
			BigDecimal khauTru, BigDecimal luongNet, String trangThai) {

		String sql = "INSERT INTO tblluong (MaCC, LuongCoBan, LuongLamThem, PhuCap, KhauTru, LuongNet, TrangThai) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?)";

		try {
			PreparedStatement ps = connection.prepareStatement(sql);
			ps.setInt(1, maCC);
			ps.setBigDecimal(2, luongCoBan);
			ps.setBigDecimal(3, luongLamThem);
			ps.setBigDecimal(4, phuCap);
			ps.setBigDecimal(5, khauTru);
			ps.setBigDecimal(6, luongNet);
			ps.setString(7, trangThai);

			int rows = ps.executeUpdate();
			return rows > 0; 

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}
	public boolean daTinhLuong(int maCC) {
	    String sql = "SELECT COUNT(*) FROM tblluong WHERE MaCC = ?";
	    try {
	    	PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maCC);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            return rs.getInt(1) > 0;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return false;
	}

}