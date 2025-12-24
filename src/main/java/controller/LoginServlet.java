package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Admin;
import model.DanhSachPB;

import java.io.IOException;
import java.util.List;

import dal.DanhSachPBDAO;
import dal.LoginDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public LoginServlet() { super(); }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String u_S = request.getParameter("user");
        String p = request.getParameter("pass");
        int u = Integer.parseInt(u_S);

        LoginDAO d = new LoginDAO();
        Admin a = d.check(u, p);
        HttpSession session = request.getSession();

        if(a == null) {
            request.setAttribute("error", "Tài khoản mật khẩu không chính xác!");
            request.getRequestDispatcher("Login.jsp").forward(request, response);
        } else {
            session.setAttribute("account", a);
            session.setAttribute("MaNV", a.getMaNV()); 
            session.setAttribute("username", a.getHoTenNV());

            DanhSachPBDAO pbdao = new DanhSachPBDAO();
            List<DanhSachPB> listPB = pbdao.getDanhSachPBAll();
            session.setAttribute("TenPBCC", listPB);
            if(session.getAttribute("tenpbcc") == null && !listPB.isEmpty()) {
                session.setAttribute("tenpbcc", listPB.get(0));
            }

            List<DanhSachPB> listPBNV = pbdao.getDanhSachPBAll();
            session.setAttribute("PhongBan", listPBNV);
            if(session.getAttribute("PhongBan_Selected") == null && !listPB.isEmpty()) {
                session.setAttribute("PhongBan_Selected", listPB.get(0));
            }
            if(a.getQuyenTC() == 1) {
                request.getRequestDispatcher("index.jsp").forward(request, response);
            } else {
                request.getRequestDispatcher("NhanVien.jsp").forward(request, response);
            }
        }
    }

}
