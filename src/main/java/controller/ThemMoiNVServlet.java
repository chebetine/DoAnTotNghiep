package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.DanhSachNV;
import model.DanhSachPB;

import java.io.IOException;
import java.util.List;

import dal.DanhSachNVDAO;
import dal.DanhSachPBDAO;

/**
 * Servlet implementation class ThemMoiNVServlet
 */
@WebServlet("/ThemMoiNVServlet")
public class ThemMoiNVServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ThemMoiNVServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    HttpSession session = request.getSession();

	    DanhSachPBDAO pbdao = new DanhSachPBDAO();
	    List<DanhSachPB> listPB = pbdao.getDanhSachPBAll();

	    // Lưu danh sách phòng ban vào session
	    session.setAttribute("PhongBan", listPB);

	    // Lưu phòng ban đầu tiên (nếu cần)
	    if (session.getAttribute("PhongBan_Selected") == null && !listPB.isEmpty()) {
	        session.setAttribute("PhongBan_Selected", listPB.get(0));
	    }
	}


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		DanhSachNVDAO nvd = new DanhSachNVDAO();
		String hoten = request.getParameter("hoTenNV");
		String ngaysinh = request.getParameter("ngaySinh");
		String matkhau = ngaysinh;
		String gioitinh = request.getParameter("gioiTinh");
		String diachi = request.getParameter("diaChi");
		String sodt = request.getParameter("soDT");
		String email = request.getParameter("email");
		String maPB_s = request.getParameter("phongBan");
		String maCV_s = request.getParameter("chucVu");
		int maPB = 0;
		int maCV = 0;
		int QuyenTC = (maCV == 4) ? 1 : 0;

		if (maPB_s != null && !maPB_s.isEmpty()) {
			maPB = Integer.parseInt(maPB_s);
		}
		if (maCV_s != null && !maCV_s.isEmpty()) {
			maCV = Integer.parseInt(maCV_s);
		}
		DanhSachNV nv = new DanhSachNV(0, matkhau, hoten, ngaysinh, gioitinh, diachi, sodt, email, maPB, maCV, QuyenTC);
		nvd.insert(nv);
		HttpSession session = request.getSession();
		String tb = "Thêm nhân viên thành công!";
		session.setAttribute("ThongBao", tb);
		request.getRequestDispatcher("ThemMoiNV.jsp").forward(request, response);
	}

}
