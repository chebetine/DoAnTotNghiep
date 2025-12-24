package dal;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.DanhSachCV;
import model.DonGia;
import model.LuongCoBan;

public class DonGiaDAO extends KetNoi {
	public List<DonGia> getDanhSachDG() {
		List<DonGia> list = new ArrayList<>();
		String sql = "Select * from tblchucvu cv join tblluongcoban lcb on lcb.MaCV = cv.MaCV WHERE cv.MaCV <> 3 ";
		try {
			PreparedStatement ps = connection.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				int MaLCB, MaCV;
				BigDecimal LuongTangCa, LuongMotBuoi;
				String TenCV;
				MaLCB = rs.getInt("MaLCB");
				MaCV = rs.getInt("MaCV");
				LuongTangCa = rs.getBigDecimal("LuongTangCaMotNgay");
				LuongMotBuoi = rs.getBigDecimal("LuongMotBuoi");
				TenCV = rs.getString("TenCV");
				DanhSachCV cv = new DanhSachCV(MaCV, TenCV, null);
				LuongCoBan lcb = new LuongCoBan(MaLCB, MaCV, LuongMotBuoi, LuongTangCa);
				DonGia dg = new DonGia(cv, lcb);
				list.add(dg);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	public void capNhatDonGia(int maLCB, BigDecimal luongMotBuoi, BigDecimal luongTangCa) {

		String sql = """
				    UPDATE tblluongcoban
				    SET LuongMotBuoi = ?,
				        LuongTangCaMotNgay = ?
				    WHERE MaLCB = ?
				""";

		try (PreparedStatement ps = connection.prepareStatement(sql)) {
			ps.setBigDecimal(1, luongMotBuoi);
			ps.setBigDecimal(2, luongTangCa);
			ps.setInt(3, maLCB);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}