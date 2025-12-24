package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.DanhSachNV;
import model.DanhSachPB;
import model.NhaVienPhongBan;

import java.io.IOException;
import java.util.List;

import dal.DanhSachNVDAO;
import dal.DanhSachPBDAO;

/**
 * Servlet implementation class DanhSachNVnoPBServlet
 */
@WebServlet("/DanhSachNVnoPBServlet")
public class DanhSachNVnoPBServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DanhSachNVnoPBServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String maCV_s = request.getParameter("MaCV");
		int maCV = 2;
		DanhSachNVDAO nvd = new DanhSachNVDAO();
		List<DanhSachNV> list = nvd.getDanhSachNVnoPB();
		HttpSession session = request.getSession();
		
		session.setAttribute("NhanVienNoPB", list);
		request.setAttribute("maCV", maCV);
		request.getRequestDispatcher("ChiTietPB.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
