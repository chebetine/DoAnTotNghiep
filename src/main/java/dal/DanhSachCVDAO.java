package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.DanhSachCV;

public class DanhSachCVDAO extends KetNoi{
	public List<DanhSachCV> getDanhSachCVAll(){
		List<DanhSachCV> list = new ArrayList<>();
		String sql = "Select * from tblchucvu";
		try {
			PreparedStatement ps = connection.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int MaCV;
				String TenCV, MoTa;
				MaCV = rs.getInt("MaCV");
				TenCV = rs.getString("TenCV");
				MoTa = rs.getString("MoTa");
				DanhSachCV cv = new DanhSachCV(MaCV, TenCV, MoTa);
				list.add(cv);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
}
