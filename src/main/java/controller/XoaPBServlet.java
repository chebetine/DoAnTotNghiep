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
 * Servlet implementation class XoaPBServlet
 */
@WebServlet("/XoaPBServlet")
public class XoaPBServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public XoaPBServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String maPB_s = request.getParameter("MaPB");
        int maPB = Integer.parseInt(maPB_s);
        DanhSachPBDAO ncd = new DanhSachPBDAO();
        ncd.delete(maPB);
        response.sendRedirect("DanhSachPBServlet");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
