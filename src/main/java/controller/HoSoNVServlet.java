package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

import model.Admin;
import model.DanhSachNV;
import model.DanhSachPB;
import dal.DanhSachNVDAO;
import dal.DanhSachPBDAO;

@WebServlet("/HoSoNVServlet")
public class HoSoNVServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public HoSoNVServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Admin acc = (Admin) session.getAttribute("account");

        if (acc == null) {
            // Nếu chưa đăng nhập -> quay lại Login.jsp
            response.sendRedirect("Login.jsp");
            return;
        }

        int maNV = acc.getMaNV(); // 🔹 Lấy mã nhân viên đang đăng nhập

        // Lấy thông tin nhân viên từ DB
        DanhSachNVDAO nvd = new DanhSachNVDAO();
        DanhSachPBDAO pbd = new DanhSachPBDAO();

        DanhSachNV nv = nvd.getDanhSachNVById(maNV);
        List<DanhSachPB> pbl = pbd.getDanhSachTenPB();

        request.setAttribute("DanhSachNV", nv);
        request.setAttribute("Data", pbl);

        request.getRequestDispatcher("HoSoNV.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
