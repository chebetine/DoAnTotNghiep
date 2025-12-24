package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.HoSoLuuTru;

public class HoSoLuuTruDAO extends KetNoi{
	public List<HoSoLuuTru> getDanhSachAll(){
		List<HoSoLuuTru> list = new ArrayList<>();
		String sql = "select * from tblhosoluutru";
		try {
			PreparedStatement ps = connection.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int MaHS, MaNV;
		        String HoTenNV, NgaySinh, GioiTinh, DiaChi, SoDT, Email, LyDo;
		        MaHS = rs.getInt("MaHS");
		        MaNV = rs.getInt("MaNV");
		        HoTenNV = rs.getString("HoTenNV");
		        NgaySinh = rs.getString("NgaySinh");
		        GioiTinh = rs.getString("GioiTinh");
		        DiaChi = rs.getString("DiaChi");
		        SoDT = rs.getString("SoDT");
		        Email = rs.getString("Email");
		        LyDo = rs.getString("LyDo");
		        HoSoLuuTru hs = new HoSoLuuTru(MaHS, MaNV, HoTenNV, NgaySinh, GioiTinh, DiaChi, SoDT, Email, LyDo);
		        list.add(hs);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
}
