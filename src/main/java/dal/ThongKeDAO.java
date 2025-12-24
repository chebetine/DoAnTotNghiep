package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.LuongTB;
import model.ThongKeXL;

public class ThongKeDAO extends KetNoi{
	public int ThongKeSLAll() {
	    int SL = 0;
	    String sql = "SELECT COUNT(*) FROM tblnhanvien";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            SL = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return SL;
	}
	public int ThongKeSLPB(int maPB) {
	    int SL = 0;
	    String sql = "SELECT COUNT(*) FROM tblnhanvien nv join tblphongban pb on pb.MaPB = nv.MaPB where pb.MaPB = ?";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            SL = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return SL;
	}
	public int ThongKeQLAll() {
	    int Sl = 0;
	    String sql = "Select count(MaCV) from tblnhanvien where MaCV = 1";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKeQLPB(int maPB) {
	    int Sl = 0;
	    String sql = "Select count(*) from tblnhanvien nv join tblphongban pb on pb.MaPB = nv.MaPB where nv.MaCV = 1 and pb.MaPB = ?";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKeNVAll() {
	    int Sl = 0;
	    String sql = "Select count(MaCV) from tblnhanvien where MaCV = 2";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKeNVPB(int maPB) {
	    int Sl = 0;
	    String sql = "Select count(*) from tblnhanvien nv join tblphongban pb on pb.MaPB = nv.MaPB where nv.MaCV = 2 and pb.MaPB = ?";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKeNamAll() {
	    int Sl = 0;
	    String sql = "Select count(GioiTinh) from tblnhanvien where GioiTinh = 'Nam'";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKeNamPB(int maPB) {
	    int Sl = 0;
	    String sql = "Select count(*) from tblnhanvien nv join tblphongban pb on pb.MaPB = nv.MaPB where nv.GioiTinh = 'Nam' and pb.MaPB =?";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKeNuAll() {
	    int Sl = 0;
	    String sql = "Select count(GioiTinh) from tblnhanvien where GioiTinh = 'Nữ'";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKeNuPB(int maPB) {
	    int Sl = 0;
	    String sql = "Select count(*) from tblnhanvien nv join tblphongban pb on pb.MaPB = nv.MaPB where nv.GioiTinh = 'Nữ' and pb.MaPB =?";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe18All() {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblnhanvien\r\n"
	    		+ "WHERE YEAR(CURDATE()) - YEAR(NgaySinh) < 18;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe18PB(int maPB) {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblnhanvien nv join tblphongban pb on pb.MaPB = nv.MaPB\r\n"
	    		+ "WHERE YEAR(CURDATE()) - YEAR(nv.NgaySinh) < 18 and pb.MaPB = ?;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe1825All() {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblnhanvien\r\n"
	    		+ "WHERE YEAR(CURDATE()) - YEAR(NgaySinh) BETWEEN 18 AND 25;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe1825PB(int maPB) {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblnhanvien nv join tblphongban pb on pb.MaPB = nv.MaPB\r\n"
	    		+ "WHERE YEAR(CURDATE()) - YEAR(nv.NgaySinh) BETWEEN 18 AND 25 and pb.MaPB = ?;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe2635All() {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblnhanvien\r\n"
	    		+ "WHERE YEAR(CURDATE()) - YEAR(NgaySinh) BETWEEN 26 AND 35;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe2635PB(int maPB) {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblnhanvien nv join tblphongban pb on pb.MaPB = nv.MaPB\r\n"
	    		+ "WHERE YEAR(CURDATE()) - YEAR(nv.NgaySinh) BETWEEN 26 AND 35 and pb.MaPB = ?;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe3650All() {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblnhanvien\r\n"
	    		+ "WHERE YEAR(CURDATE()) - YEAR(NgaySinh) BETWEEN 36 AND 50;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe3650PB(int maPB) {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblnhanvien nv join tblphongban pb on pb.MaPB = nv.MaPB\r\n"
	    		+ "WHERE YEAR(CURDATE()) - YEAR(nv.NgaySinh) BETWEEN 36 AND 50 and pb.MaPB = ?;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe50All() {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblnhanvien\r\n"
	    		+ "WHERE YEAR(CURDATE()) - YEAR(NgaySinh) >50;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe50PB(int maPB) {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblnhanvien nv join tblphongban pb on pb.MaPB = nv.MaPB\r\n"
	    		+ "WHERE YEAR(CURDATE()) - YEAR(nv.NgaySinh) >50 and pb.MaPB = ?;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe20hAll() {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblchamcong\r\n"
	    		+ "WHERE GioLamThem < 20;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe20hPB(int maPB) {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblchamcong cc join tblnhanvien nv on nv.MaNV = cc.MaNV join tblphongban pb on pb.MaPB = nv.MaPB\r\n"
	    		+ "WHERE cc.GioLamThem < 20 and pb.MaPB =?;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe40hAll() {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblchamcong\r\n"
	    		+ "WHERE GioLamThem BETWEEN 20 AND 40;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe40hPB(int maPB) {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblchamcong cc join tblnhanvien nv on nv.MaNV = cc.MaNV join tblphongban pb on pb.MaPB = nv.MaPB\r\n"
	    		+ "WHERE cc.GioLamThem BETWEEN 20 AND 40 and pb.MaPB =?;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe60hAll() {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblchamcong\r\n"
	    		+ "WHERE GioLamThem BETWEEN 40 AND 60;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe60hPB(int maPB) {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblchamcong cc join tblnhanvien nv on nv.MaNV = cc.MaNV join tblphongban pb on pb.MaPB = nv.MaPB\r\n"
	    		+ "WHERE cc.GioLamThem BETWEEN 40 AND 60 and pb.MaPB =?;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe80hAll() {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblchamcong\r\n"
	    		+ "WHERE GioLamThem BETWEEN 60 AND 80;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKe80hPB(int maPB) {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblchamcong cc join tblnhanvien nv on nv.MaNV = cc.MaNV join tblphongban pb on pb.MaPB = nv.MaPB\r\n"
	    		+ "WHERE cc.GioLamThem BETWEEN 60 AND 80 and pb.MaPB =?;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKetren80hAll() {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblchamcong\r\n"
	    		+ "WHERE GioLamThem>80;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public int ThongKetren80hPB(int maPB) {
	    int Sl = 0;
	    String sql = "SELECT count(*)\r\n"
	    		+ "FROM tblchamcong cc join tblnhanvien nv on nv.MaNV = cc.MaNV join tblphongban pb on pb.MaPB = nv.MaPB\r\n"
	    		+ "WHERE cc.GioLamThem >80 and pb.MaPB =?;";
	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, maPB);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	        	Sl = rs.getInt(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return Sl;
	}
	public LuongTB getLuongTbThang(int nam) {
	    String sql = "SELECT \r\n"
	            + "    COALESCE(AVG(CASE WHEN m.Thang = 1 THEN l.LuongNet END), 0) AS T1,\r\n"
	            + "    COALESCE(AVG(CASE WHEN m.Thang = 2 THEN l.LuongNet END), 0) AS T2,\r\n"
	            + "    COALESCE(AVG(CASE WHEN m.Thang = 3 THEN l.LuongNet END), 0) AS T3,\r\n"
	            + "    COALESCE(AVG(CASE WHEN m.Thang = 4 THEN l.LuongNet END), 0) AS T4,\r\n"
	            + "    COALESCE(AVG(CASE WHEN m.Thang = 5 THEN l.LuongNet END), 0) AS T5,\r\n"
	            + "    COALESCE(AVG(CASE WHEN m.Thang = 6 THEN l.LuongNet END), 0) AS T6,\r\n"
	            + "    COALESCE(AVG(CASE WHEN m.Thang = 7 THEN l.LuongNet END), 0) AS T7,\r\n"
	            + "    COALESCE(AVG(CASE WHEN m.Thang = 8 THEN l.LuongNet END), 0) AS T8,\r\n"
	            + "    COALESCE(AVG(CASE WHEN m.Thang = 9 THEN l.LuongNet END), 0) AS T9,\r\n"
	            + "    COALESCE(AVG(CASE WHEN m.Thang = 10 THEN l.LuongNet END), 0) AS T10,\r\n"
	            + "    COALESCE(AVG(CASE WHEN m.Thang = 11 THEN l.LuongNet END), 0) AS T11,\r\n"
	            + "    COALESCE(AVG(CASE WHEN m.Thang = 12 THEN l.LuongNet END), 0) AS T12\r\n"
	            + "FROM \r\n"
	            + "    (SELECT 1 AS Thang UNION ALL\r\n"
	            + "     SELECT 2 UNION ALL\r\n"
	            + "     SELECT 3 UNION ALL\r\n"
	            + "     SELECT 4 UNION ALL\r\n"
	            + "     SELECT 5 UNION ALL\r\n"
	            + "     SELECT 6 UNION ALL\r\n"
	            + "     SELECT 7 UNION ALL\r\n"
	            + "     SELECT 8 UNION ALL\r\n"
	            + "     SELECT 9 UNION ALL\r\n"
	            + "     SELECT 10 UNION ALL\r\n"
	            + "     SELECT 11 UNION ALL\r\n"
	            + "     SELECT 12) m\r\n"
	            + "LEFT JOIN \r\n"
	            + "    tblchamcong cc ON cc.Thang = m.Thang AND cc.Nam = ?\r\n"
	            + "LEFT JOIN \r\n"
	            + "    tblluong l ON cc.MaCC = l.MaCC;";

	    LuongTB ltb = null;

	    try {
	        PreparedStatement ps = connection.prepareStatement(sql);
	        ps.setInt(1, nam);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            double T1 = rs.getDouble("T1");
	            double T2 = rs.getDouble("T2");
	            double T3 = rs.getDouble("T3");
	            double T4 = rs.getDouble("T4");
	            double T5 = rs.getDouble("T5");
	            double T6 = rs.getDouble("T6");
	            double T7 = rs.getDouble("T7");
	            double T8 = rs.getDouble("T8");
	            double T9 = rs.getDouble("T9");
	            double T10 = rs.getDouble("T10");
	            double T11 = rs.getDouble("T11");
	            double T12 = rs.getDouble("T12");

	            ltb = new LuongTB(T1, T2, T3, T4, T5, T6, T7, T8, T9, T10, T11, T12);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return ltb;
	}
	public ThongKeXL getThongKeByNam(int nam) {
		String sql ="SELECT \r\n"
				+ "    COALESCE(SUM(CASE WHEN xl.XepLoai = 'Xuất sắc' THEN 1 END), 0) AS xs,\r\n"
				+ "    COALESCE(SUM(CASE WHEN xl.XepLoai = 'Tốt' THEN 1 END), 0) AS tot,\r\n"
				+ "    COALESCE(SUM(CASE WHEN xl.XepLoai = 'Khá' THEN 1 END), 0) AS kha,\r\n"
				+ "    COALESCE(SUM(CASE WHEN xl.XepLoai = 'Trung bình' THEN 1 END), 0) AS tb,\r\n"
				+ "    COALESCE(SUM(CASE WHEN xl.XepLoai = 'Yếu' THEN 1 END), 0) AS yeu,\r\n"
				+ "    COALESCE(SUM(CASE WHEN xl.XepLoai = 'Cảnh báo' THEN 1 END), 0) AS cb\r\n"
				+ "FROM \r\n"
				+ "    tblxeploai xl\r\n"
				+ "LEFT JOIN \r\n"
				+ "    tblchamcong cc ON xl.MaCC = cc.MaCC\r\n"
				+ "WHERE \r\n"
				+ "    cc.MaCC IS NOT NULL\r\n"
				+ "    AND cc.Nam = ?\r\n"
				+ "";
		ThongKeXL tkxl = null;
		try {
			PreparedStatement ps = connection.prepareStatement(sql);
			ps.setInt(1, nam);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				String xs, tot, kha, tb, yeu, cb;
				xs = rs.getString("xs");
				tot = rs.getString("tot");
				kha = rs.getString("kha");
				tb = rs.getString("tb");
				yeu = rs.getString("yeu");
				cb = rs.getString("cb");
				tkxl = new ThongKeXL(xs, tot, kha, tb, yeu, cb);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		return tkxl;
	}
}
