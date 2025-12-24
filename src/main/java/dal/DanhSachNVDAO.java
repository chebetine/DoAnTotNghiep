package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.DanhSachCV;
import model.DanhSachNV;
import model.DanhSachPB;
import model.NhaVienPhongBan;

public class DanhSachNVDAO extends KetNoi{
	public List<NhaVienPhongBan> getDanhSachNVAll() {
		List<NhaVienPhongBan> list = new ArrayList<>();
		String sql = "select * from tblnhanvien nv join tblphongban pb on pb.MaPB = nv.MaPB join tblchucvu cv on cv.MaCV = nv.MaCV";
		try {
		    PreparedStatement ps = connection.prepareStatement(sql);
		    ResultSet rs = ps.executeQuery();
		    while (rs.next()) {
		        int MaNV, MaPB, MaCV, QuyenTC;
		        String MatKhau, HoTenNV, NgaySinh, GioiTinh, DiaChi, SoDT, Email, TenPB, MoTa, NgayTao, TenCV;

		        MaNV = rs.getInt("MaNV");
		        MatKhau = rs.getString("MatKhau");
		        HoTenNV = rs.getString("HoTenNV");
		        NgaySinh = rs.getDate("NgaySinh").toString();
		        GioiTinh = rs.getString("GioiTinh");
		        DiaChi = rs.getString("DiaChi");
		        SoDT = rs.getString("SoDT");
		        Email = rs.getString("Email");
		        MaPB = rs.getInt("MaPB");
		        MaCV = rs.getInt("MaCV");
		        QuyenTC = rs.getInt("QuyenTC");
		        TenPB = rs.getString("TenPB");
		        NgayTao = rs.getString("NgayTao");
		        MoTa = null;
		        TenCV = rs.getString("TenCV");
		        
		        DanhSachNV n = new DanhSachNV(MaNV, MatKhau, HoTenNV, NgaySinh, GioiTinh, DiaChi, SoDT, Email, MaPB, MaCV, QuyenTC);
		        DanhSachPB b = new DanhSachPB(MaPB, TenPB, NgayTao, MaNV, HoTenNV, MoTa);
		        DanhSachCV c = new DanhSachCV(MaCV, TenCV, MoTa);
		        NhaVienPhongBan nvpb = new NhaVienPhongBan(n, b, c);
		        list.add(nvpb);
		    }
		} catch (SQLException e) {
		    e.printStackTrace();
		}

		return list;
		
	}
	public List<NhaVienPhongBan> getDanhSachNVByPBAll(int maPB) {
		List<NhaVienPhongBan> list = new ArrayList<>();
		String sql = "select * from tblnhanvien nv join tblphongban pb on pb.MaPB = nv.MaPB join tblchucvu cv on cv.MaCV = nv.MaCV where pb.MaPB = ?";
		try {
		    PreparedStatement ps = connection.prepareStatement(sql);
		    ps.setInt(1, maPB);
		    ResultSet rs = ps.executeQuery();
		    while (rs.next()) {
		        int MaNV, MaPB, MaCV, QuyenTC;
		        String MatKhau, HoTenNV, NgaySinh, GioiTinh, DiaChi, SoDT, Email, TenPB, MoTa, NgayTao, TenCV;

		        MaNV = rs.getInt("MaNV");
		        MatKhau = rs.getString("MatKhau");
		        HoTenNV = rs.getString("HoTenNV");
		        NgaySinh = rs.getDate("NgaySinh").toString();
		        GioiTinh = rs.getString("GioiTinh");
		        DiaChi = rs.getString("DiaChi");
		        SoDT = rs.getString("SoDT");
		        Email = rs.getString("Email");
		        MaPB = rs.getInt("MaPB");
		        MaCV = rs.getInt("MaCV");
		        QuyenTC = rs.getInt("QuyenTC");
		        TenPB = rs.getString("TenPB");
		        NgayTao = rs.getString("NgayTao");
		        MoTa = null;
		        TenCV = rs.getString("TenCV");
		        
		        DanhSachNV n = new DanhSachNV(MaNV, MatKhau, HoTenNV, NgaySinh, GioiTinh, DiaChi, SoDT, Email, MaPB, MaCV, QuyenTC);
		        DanhSachPB b = new DanhSachPB(MaPB, TenPB, NgayTao, MaNV, HoTenNV, MoTa);
		        DanhSachCV c = new DanhSachCV(MaCV, TenCV, MoTa);
		        NhaVienPhongBan nvpb = new NhaVienPhongBan(n, b, c);
		        list.add(nvpb);
		    }
		} catch (SQLException e) {
		    e.printStackTrace();
		}

		return list;
		
	}
	public DanhSachNV getDanhSachNVById(int id) {
		String sql ="select * from tblnhanvien where MaNV = ?";
		
		try {
			PreparedStatement ps = connection.prepareStatement(sql);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				String MatKhau, HoTenNV, NgaySinh, GioiTinh, DiaChi, SoDT, Email;
				int MaPB, MaCV, QuyenTC;
				MatKhau = rs.getString("MatKhau");
				HoTenNV = rs.getString("HoTenNV");
				NgaySinh = rs.getString("NgaySinh");
				GioiTinh = rs.getString("GioiTinh");
				DiaChi = rs.getString("DiaChi");
				SoDT = rs.getString("SoDT");
				Email = rs.getString("Email");
				MaPB = rs.getInt("MaPB");
				MaCV = rs.getInt("MaCV");
				QuyenTC = rs.getInt("QuyenTC");
				DanhSachNV nv= new DanhSachNV(id, MatKhau, HoTenNV, NgaySinh, GioiTinh, DiaChi, SoDT, Email, MaPB, MaCV, QuyenTC);
				return nv;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public List<DanhSachNV> getDanhSachNVnoPB() {
		List<DanhSachNV> list = new ArrayList<>();
		String sql = "select * from tblnhanvien where MaPB = 1";
		
		try {
			PreparedStatement ps = connection.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				String MatKhau, HoTenNV, NgaySinh, GioiTinh, DiaChi, SoDT, Email;
				int MaPB, MaCV, QuyenTC, MaNV;
				MaNV = rs.getInt("MaNV");
				MatKhau = rs.getString("MatKhau");
				HoTenNV = rs.getString("HoTenNV");
				NgaySinh = rs.getString("NgaySinh");
				GioiTinh = rs.getString("GioiTinh");
				DiaChi = rs.getString("DiaChi");
				SoDT = rs.getString("SoDT");
				Email = rs.getString("Email");
				MaPB = rs.getInt("MaPB");
				MaCV = rs.getInt("MaCV");
				QuyenTC = rs.getInt("QuyenTC");
				DanhSachNV nv= new DanhSachNV(MaNV, MatKhau, HoTenNV, NgaySinh, GioiTinh, DiaChi, SoDT, Email, MaPB, MaCV, QuyenTC);
				list.add(nv);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Nhan vien ko pb dao: "+ list);
		return list;
	}
	
	public void insert(DanhSachNV nv) {
	    String sql = "INSERT INTO `qlnsdoancn`.`tblnhanvien`"
	               + "(`MatKhau`,`HoTenNV`,`NgaySinh`,`GioiTinh`,`DiaChi`,`SoDT`,`Email`,`MaPB`,`MaCV`,`QuyenTC`)"
	               + "VALUES (?,?,?,?,?,?,?,?,?,?);";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setString(1, nv.getMatKhau());
	        ps.setString(2, nv.getHoTenNV());
	        ps.setDate(3, java.sql.Date.valueOf(nv.getNgaySinh()));
	        ps.setString(4, nv.getGioiTinh());
	        ps.setString(5, nv.getDiaChi());
	        ps.setString(6, nv.getSoDT());
	        ps.setString(7, nv.getEmail());
	        ps.setInt(8, nv.getMaPB());
	        ps.setInt(9, nv.getMaCV());
	        int quyenTC = (nv.getMaCV() == 4) ? 1 : 0;
	        ps.setInt(10, quyenTC);

	        ps.executeUpdate();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	
	public void update(DanhSachNV nv) {
	    String sql = "UPDATE `qlnsdoancn`.`tblnhanvien` "
	               + "SET `MatKhau` = ?, `HoTenNV` = ?, `NgaySinh` = ?, `GioiTinh` = ?, "
	               + "`DiaChi` = ?, `SoDT` = ?, `Email` = ?, `MaPB` = ?, `MaCV` = ?, `QuyenTC` = ? "
	               + "WHERE `MaNV` = ?;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setString(1, nv.getMatKhau());
	        ps.setString(2, nv.getHoTenNV());
	        ps.setDate(3, java.sql.Date.valueOf(nv.getNgaySinh())); // nếu NgaySinh là String yyyy-MM-dd
	        ps.setString(4, nv.getGioiTinh());
	        ps.setString(5, nv.getDiaChi());
	        ps.setString(6, nv.getSoDT());
	        ps.setString(7, nv.getEmail());
	        ps.setInt(8, nv.getMaPB());
	        ps.setInt(9, nv.getMaCV());

	        // Gán quyền tự động
	        int quyenTC = (nv.getMaCV() == 4) ? 1 : 0;
	        ps.setInt(10, quyenTC);

	        ps.setInt(11, nv.getMaNV());

	        ps.executeUpdate();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	
	public void delete(DanhSachNV nv, String lyDo) {
		String sql5 ="INSERT INTO `qlnsdoancn`.`tblhosoluutru`\r\n"
				+ "(`MaNV`, `HoTenNV`,`NgaySinh`,`GioiTinh`,`DiaChi`,`SoDT`,`Email`,`LyDo`)\r\n"
				+ "VALUES (?,?,?,?,?,?,?,?);";
		String sql ="delete l from tblluong l join tblchamcong cc on cc.MaCC = l.MaCC join tblnhanvien nv on nv.MaNV = cc.MaNV where nv.MaNV = ?";
		String sql1 ="delete xl from tblxeploai xl join tblchamcong cc on cc.MaCC = xl.MaCC join tblnhanvien nv on nv.MaNV = cc.MaNV where nv.MaNV = ?";
		String sql2 ="delete cc from tblchamcong cc join tblnhanvien nv on nv.MaNV = cc.MaNV where nv.MaNV = ?";
		String sql4 ="delete yc from tblyeucau yc join tblnhanvien nv on nv.MaNV = yc.MaNV where nv.MaNV = ?";
		String sql3 ="delete from tblnhanvien where MaNV = ?";
		try {
			
			PreparedStatement ps = connection.prepareStatement(sql);
			PreparedStatement ps1 = connection.prepareStatement(sql1);
			PreparedStatement ps2 = connection.prepareStatement(sql2);
			PreparedStatement ps3 = connection.prepareStatement(sql3);
			PreparedStatement ps4 = connection.prepareStatement(sql4);
			PreparedStatement ps5 = connection.prepareStatement(sql5);
			
			ps.setInt(1, nv.getMaNV());
			ps1.setInt(1, nv.getMaNV());
			ps2.setInt(1, nv.getMaNV());
			ps3.setInt(1, nv.getMaNV());
			ps4.setInt(1, nv.getMaNV());
			ps5.setInt(1, nv.getMaNV());
			ps5.setString(2, nv.getHoTenNV());
			ps5.setString(3, nv.getNgaySinh());
			ps5.setString(4, nv.getGioiTinh());
			ps5.setString(5, nv.getDiaChi());
			ps5.setString(6, nv.getSoDT());
			ps5.setString(7, nv.getEmail());
			ps5.setString(8, lyDo);		
			ps5.executeUpdate();
			ps.executeUpdate();
			ps1.executeUpdate();
			ps2.executeUpdate();
			ps4.executeUpdate();
			ps3.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
