package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.DiemDanh;
import dal.DiemDanhDAO;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.sql.Time;
import java.sql.SQLException;

@WebServlet("/DiemDanhServlet")
public class DiemDanhServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            String maNVStr = request.getParameter("MaNV");
            System.out.println("Servlet nhận được dữ liệu: MaNV=" + maNVStr);

            if (maNVStr == null || maNVStr.trim().isEmpty()) {
                out.print("{\"status\":\"fail\",\"message\":\"MaNV trống\"}");
                return;
            }

            int maNVNhanDien = Integer.parseInt(maNVStr.trim());

            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("MaNV") == null) {
                out.print("{\"status\":\"fail\",\"message\":\"Chưa đăng nhập\"}");
                return;
            }

            int maNVLogin = (Integer) session.getAttribute("MaNV");
            String username = (String) session.getAttribute("username");

            if (maNVLogin != maNVNhanDien) {
                out.print("{\"status\":\"fail\",\"message\":\"Bạn không đúng là " + username + "\"}");
                return;
            }

            Date today = new Date(System.currentTimeMillis());
            Time now = new Time(System.currentTimeMillis());

            int hour = now.toLocalTime().getHour();
            String loai;
            if(hour >= 8 && hour < 11) loai = "Sang";
            else if(hour >= 13 && hour < 17) loai = "Chieu";
            else if(hour >= 18 && hour <= 22) loai = "TangCa";
            else loai = "Sang";

            DiemDanh dd = new DiemDanh();
            dd.setMaNV(maNVNhanDien);
            dd.setNgayDiemDanh(today);
            dd.setLoai(loai);
            dd.setGioDiemDanh(now);
            dd.setViTriIP(request.getRemoteAddr());
            dd.setTrangThaiIP("HopLe");

            System.out.println("Dữ liệu gửi sang DAO: " + dd);

            try {
                boolean ok = new DiemDanhDAO().insertDiemDanh(dd);
                if (ok) {
                    out.print("{\"status\":\"success\",\"message\":\"Điểm danh thành công! Ca: " + loai + "\",\"username\":\"" + username + "\"}");
                }

            } catch (SQLException e) {
                if("Duplicate".equals(e.getMessage())) {
                    out.print("{\"status\":\"fail\",\"message\":\"Bạn đã điểm danh ca này rồi!\"}");
                } else {
                    e.printStackTrace();
                    out.print("{\"status\":\"error\",\"message\":\"Vui lòng kiểm tra lại chất lượng ảnh và đảm bảo nguồn sáng\"}");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.print("{\"status\":\"error\",\"message\":\"Vui lòng kiểm tra lại chất lượng ảnh và đảm bảo nguồn sáng\"}");
        } finally {
            out.flush();
        }
    }
}
