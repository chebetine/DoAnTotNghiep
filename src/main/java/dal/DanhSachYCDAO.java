package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import model.DanhSachCV;
import model.DanhSachNV;
import model.DanhSachPB;
import model.DanhSachYC;
import model.NhaVienPhongBan;
import model.NhanVienYC;

public class DanhSachYCDAO extends KetNoi{
	public List<NhanVienYC> getDanhSachAll(){
		List<NhanVienYC> list = new ArrayList<>();
		String sql = "select * from tblyeucau yc join tblnhanvien nv on nv.MaNV = yc.MaNV join tblphongban pb on pb.MaPB = nv.MaPB join tblchucvu cv on cv.MaCV = nv.MaCV";
		try {
			PreparedStatement ps = connection.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int MaYC, MaNV;
				String LoaiYC, NgayYC, NgayBD, NgayKT, TrangThai, MoTa, PhanHoi, HoTenNV, TenPB, TenCV, SoDT;
				MaYC = rs.getInt("MaYC");
				MaNV = rs.getInt("MaNV");
				HoTenNV = rs.getString("HoTenNV");
				SoDT = rs.getString("SoDT");
				TenPB = rs.getString("TenPB");
				TenCV = rs.getString("TenCV");
				LoaiYC = rs.getString("LoaiYC");
				NgayYC = rs.getString("NgayYC");
				NgayBD = rs.getString("NgayBD");
				NgayKT = rs.getString("NgayKT");
				TrangThai = rs.getString("TrangThai");
				MoTa = rs.getString("MoTa");
				PhanHoi = rs.getString("PhanHoi");
				DanhSachNV n = new DanhSachNV(MaNV, null, HoTenNV, null, null, null, SoDT, null, 0, 0, 0);
		        DanhSachPB b = new DanhSachPB(0, TenPB, null, MaNV, HoTenNV, MoTa);
		        DanhSachCV c = new DanhSachCV(0, TenCV, MoTa);
		        DanhSachYC yc = new DanhSachYC(MaYC, MaNV, LoaiYC, NgayYC, NgayBD, NgayKT, TrangThai, MoTa, PhanHoi);
		        NhaVienPhongBan nvpb = new NhaVienPhongBan(n,b,c);
		        NhanVienYC nvyc = new NhanVienYC(nvpb,yc);
				list.add(nvyc);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
}
