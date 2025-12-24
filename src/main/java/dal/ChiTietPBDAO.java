package dal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.ChiTietPB;

public class ChiTietPBDAO extends KetNoi {

    public List<ChiTietPB> getChiTietPB(int maPB, int maCV) {
        List<ChiTietPB> list = new ArrayList<>();
        String sql = "SELECT HoTenNV, NgaySinh, GioiTinh, DiaChi, SoDT, Email FROM tblnhanvien WHERE MaPB = ? AND MaCV = ?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, maPB);
            ps.setInt(2, maCV);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String hoTenNV = rs.getString("HoTenNV");
                String ngaySinh = rs.getString("NgaySinh");
                String gioiTinh = rs.getString("GioiTinh");
                String diaChi = rs.getString("DiaChi");
                String soDT = rs.getString("SoDT");
                String email = rs.getString("Email");
                
                ChiTietPB c = new ChiTietPB(hoTenNV, ngaySinh, gioiTinh, diaChi, soDT, email);
                list.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return list;
    }
    public String getTenPhongBan(int maPB) {
        String tenPB = null;
        String sql = "SELECT TenPB FROM tblphongban WHERE MaPB = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, maPB);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                tenPB = rs.getString("TenPB");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tenPB;
    }
}

