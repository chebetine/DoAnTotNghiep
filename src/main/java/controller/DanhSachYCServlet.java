package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.DanhSachNV;
import model.DanhSachYC;
import model.NhanVienYC;

import java.io.IOException;
import java.util.List;

import dal.DanhSachNVDAO;
import dal.DanhSachYCDAO;

/**
 * Servlet implementation class DanhSachYCServlet
 */
@WebServlet("/DanhSachYCServlet")
public class DanhSachYCServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DanhSachYCServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		DanhSachYCDAO ycd = new DanhSachYCDAO();
		List<NhanVienYC> list = ycd.getDanhSachAll();
		HttpSession session = request.getSession();
		session.setAttribute("DanhSachYC", list);
		request.getRequestDispatcher("DanhSachYC.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
