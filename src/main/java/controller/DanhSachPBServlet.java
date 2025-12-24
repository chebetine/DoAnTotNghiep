package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.DanhSachPB;

import java.io.IOException;
import java.util.List;

import dal.DanhSachPBDAO;

/**
 * Servlet implementation class DanhSachPBServlet
 */
@WebServlet("/DanhSachPBServlet")
public class DanhSachPBServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DanhSachPBServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		DanhSachPBDAO pbd = new DanhSachPBDAO();
		List<DanhSachPB> lpb = pbd.getDanhSachPBAll();
		HttpSession session = request.getSession();
		
		session.setAttribute("DanhSachPB", lpb);
		request.getRequestDispatcher("DanhSachPB.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
