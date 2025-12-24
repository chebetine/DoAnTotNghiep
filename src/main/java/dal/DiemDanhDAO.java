package dal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import model.DiemDanh;

public class DiemDanhDAO extends KetNoi {

    public boolean insertDiemDanh(DiemDanh dd) throws SQLException {
        String sql = "INSERT INTO tbldiemdanh (MaNV, NgayDiemDanh, Loai, GioDiemDanh, ViTriIP, TrangThaiIP) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        if(connection == null || connection.isClosed()) {
            System.out.println("DAO: Connection chưa mở hoặc null!");
            return false;
        }
        System.out.println("DAO: Connection OK");
        System.out.println("DAO: Dữ liệu nhận được từ servlet: " + dd);

        connection.setAutoCommit(true);
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, dd.getMaNV());
            ps.setDate(2, dd.getNgayDiemDanh());
            ps.setString(3, dd.getLoai());
            ps.setTime(4, dd.getGioDiemDanh());
            ps.setString(5, dd.getViTriIP());
            ps.setString(6, dd.getTrangThaiIP());

            int rows = ps.executeUpdate();
            System.out.println("DAO: Rows affected = " + rows);
            return rows > 0;
        } catch (SQLException e) {
            if(e.getErrorCode() == 1062) { 
                System.out.println("DAO: Điểm danh trùng ca!");
                throw new SQLException("Duplicate");
            } else {
                System.out.println("DAO: Lỗi khi insert vào DB: " + e.getMessage());
                throw e;
            }
        }
    }
}
