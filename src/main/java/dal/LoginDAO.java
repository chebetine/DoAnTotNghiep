package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Admin;

public class LoginDAO extends KetNoi{
	public Admin check(int taikhoan, String matkhau) {
		String sql = "Select  MaNV, SoDT, MatKhau, QuyenTC, HoTenNV from tblnhanvien where SoDT = ? and MatKhau=?";
		try {
			PreparedStatement st = connection.prepareStatement(sql);
			st.setInt(1, taikhoan);
			st.setString(2, matkhau);
			ResultSet rs = st.executeQuery();
			if(rs.next()) {
				Admin a = new Admin(rs.getInt("MaNV"), rs.getInt("SoDT"), rs.getString("MatKhau"), rs.getInt("QuyenTC"), rs.getString("HoTenNV"));
				return a;
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return null;
	}
}
