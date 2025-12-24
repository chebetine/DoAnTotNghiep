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
 * Servlet implementation class ThemPBServlet
 */
@WebServlet("/ThemPBServlet")
public class ThemPBServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ThemPBServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		DanhSachPBDAO pbd = new DanhSachPBDAO();
		String tenPB = request.getParameter("tenPB");
		String ngayTao = request.getParameter("ngayTao");
		String moTa = request.getParameter("moTa");
		String maNV_s = request.getParameter("nguoiTao");
		int maNV = Integer.parseInt(maNV_s);
		
		DanhSachPB pb = new DanhSachPB(0, tenPB, ngayTao, maNV,null, moTa);
		pbd.insert(pb);
		request.getRequestDispatcher("DanhSachPBServlet").forward(request, response);
	}

}
