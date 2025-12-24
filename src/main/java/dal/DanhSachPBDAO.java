package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.DanhSachNV;
import model.DanhSachPB;

public class DanhSachPBDAO extends KetNoi{
	public List<DanhSachPB> getDanhSachPBAll(){
		List<DanhSachPB> list = new ArrayList<>();
		String sql = "select pb.*, nv.HoTenNV from tblphongban pb join tblnhanvien nv on nv.MaNV = pb.MaNV WHERE pb.MaPB <> 1";
		try {
			PreparedStatement ps = connection.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int MaPB, MaNV;
				String TenPB, NgayTao, HoTenNV, MoTa;
				
				MaPB = rs.getInt("MaPB");
				TenPB = rs.getString("TenPB");
				NgayTao = rs.getString("NgayTao");
				MaNV = rs.getInt("MaNV");
				HoTenNV = rs.getString("HoTenNV");
				MoTa = rs.getString("MoTa");
				
				DanhSachPB c = new DanhSachPB(MaPB, TenPB, NgayTao, MaNV, HoTenNV, MoTa);
				list.add(c);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	public void insert(DanhSachPB pb) {
		String sql ="INSERT INTO `qlnsdoancn`.`tblphongban`\r\n"
				+ "(`TenPB`,`NgayTao`,`MaNV`,`MoTa`)\r\n"
				+ "VALUES (?,?,?,?);";
		try {
			PreparedStatement ps = connection.prepareStatement(sql);
			ps.setString(1, pb.getTenPB());
			ps.setString(2, pb.getNgayTao());
			ps.setInt(3, pb.getMaNV());
			ps.setString(4, pb.getMoTa());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void delete(int id) {
	    String updateSql = "UPDATE tblnhanvien SET MaPB = 1, MaCV = 3 WHERE MaPB = ?";
	    String deleteSql = "DELETE FROM tblphongban WHERE MaPB = ?";
	    
	    try {
	        PreparedStatement updatePs = connection.prepareStatement(updateSql);
	        updatePs.setInt(1, id);
	        updatePs.executeUpdate();
	        
	        PreparedStatement deletePs = connection.prepareStatement(deleteSql);
	        deletePs.setInt(1, id);
	        deletePs.executeUpdate();
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	public List<DanhSachPB> getDanhSachTenPB(){
		List<DanhSachPB> list = new ArrayList<>();
		String sql = "select MaPB, TenPB from tblphongban";
		try {
			PreparedStatement ps = connection.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int MaPB;
				String TenPB;
				
				MaPB = rs.getInt("MaPB");
				TenPB = rs.getString("TenPB");
				
				DanhSachPB c = new DanhSachPB(MaPB, TenPB, null, 0, null, null);
				list.add(c);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	public List<DanhSachPB> getDanhSachTenPB2(){
		List<DanhSachPB> list = new ArrayList<>();
		String sql = "select MaPB, TenPB from tblphongban where MaPB<>1";
		try {
			PreparedStatement ps = connection.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int MaPB;
				String TenPB;
				
				MaPB = rs.getInt("MaPB");
				TenPB = rs.getString("TenPB");
				
				DanhSachPB c = new DanhSachPB(MaPB, TenPB, null, 0, null, null);
				list.add(c);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}
	public DanhSachPB getDanhSachTenPBbyId(int id) {
	    String sql = "select MaPB, TenPB from tblphongban where MaPB = ?";
	    DanhSachPB danhSachPB = null;
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, id);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            int MaPB = rs.getInt("MaPB");
	            String TenPB = rs.getString("TenPB");
	            danhSachPB = new DanhSachPB(MaPB, TenPB, null, 0, null, null);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    
	    return danhSachPB;
	}

}
