package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.DonGia;
import model.Luong;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import dal.DonGiaDAO;
import dal.LuongDAO;

/**
 * Servlet implementation class DonGiaServlet
 */
@WebServlet("/DonGiaServlet")
public class DonGiaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DonGiaServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        DonGiaDAO dgd = new DonGiaDAO();
        List<DonGia> ldg = dgd.getDanhSachDG();

        System.out.println("So dong DonGia = " + ldg.size());


        session.setAttribute("DonGia", ldg);
        request.getRequestDispatcher("HSLuong.jsp").forward(request, response);
    }


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

	    int maLCB = Integer.parseInt(request.getParameter("maLCB"));
	    BigDecimal luongMotBuoi =
	            new BigDecimal(request.getParameter("luongMotBuoi"));
	    BigDecimal luongTangCa =
	            new BigDecimal(request.getParameter("luongTangCa"));

	    DonGiaDAO dao = new DonGiaDAO();
	    dao.capNhatDonGia(maLCB, luongMotBuoi, luongTangCa);
	    System.out.println("UPDATE LCB: " + maLCB
	    	    + " | Buoi=" + luongMotBuoi
	    	    + " | TangCa=" + luongTangCa);
	    response.sendRedirect("DonGiaServlet");
	}

}
