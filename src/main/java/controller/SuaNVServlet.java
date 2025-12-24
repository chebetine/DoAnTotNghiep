package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.DanhSachNV;
import model.DanhSachPB;

import java.io.IOException;
import java.util.List;

import dal.DanhSachNVDAO;
import dal.DanhSachPBDAO;

/**
 * Servlet implementation class SuaNVServlet
 */
@WebServlet("/SuaNVServlet")
public class SuaNVServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SuaNVServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String maNV_s = request.getParameter("id");
        int maNV = Integer.parseInt(maNV_s);

        // Lấy thông tin nhân viên
        DanhSachNVDAO nvd = new DanhSachNVDAO();
        DanhSachPBDAO pbd = new DanhSachPBDAO();
        DanhSachNV nv = nvd.getDanhSachNVById(maNV);
        List<DanhSachPB> pbl = pbd.getDanhSachTenPB();
        request.setAttribute("DanhSachNV", nv);
        request.setAttribute("Data", pbl);

        // Forward dữ liệu đến JSP
        request.getRequestDispatcher("ChinhSuaNV.jsp").forward(request, response);
    }


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		DanhSachNVDAO nvd = new DanhSachNVDAO();
		String maNV_s = request.getParameter("id");
		String hoten = request.getParameter("hoTenNV");
		String ngaysinh = request.getParameter("ngaySinh");
		String matkhau = ngaysinh;
		String gioitinh = request.getParameter("gioiTinh");
		String diachi = request.getParameter("diaChi");
		String sodt = request.getParameter("soDT");
		String email = request.getParameter("email");
		String maPB_s = request.getParameter("phongBan");
		String maCV_s = request.getParameter("chucVu");
		int quyenTC = 0;
		int maNV;
		maNV = Integer.parseInt(maNV_s);
		int maPB = 0, maCV = 0;
		if (maPB_s != null && !maPB_s.isEmpty()) {
		    maPB = Integer.parseInt(maPB_s);
		}
		if (maCV_s != null && !maCV_s.isEmpty()) {
		    maCV = Integer.parseInt(maCV_s);
		}
		DanhSachNV nv = new DanhSachNV(maNV, matkhau, hoten, ngaysinh, gioitinh, diachi, sodt, email, maPB, maCV, quyenTC);
		nvd.update(nv);
		response.sendRedirect("DanhSachNVServlet");
	}

}
