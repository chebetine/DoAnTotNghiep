package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.DanhSachNVCC;
import model.DanhSachPB;

import java.io.IOException;
import java.util.List;

import dal.DanhSachCCDAO;
import dal.DanhSachPBDAO;

/**
 * Servlet implementation class DanhSachNVCCServlet
 */
@WebServlet("/DanhSachNVCCServlet")
public class DanhSachNVCCServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DanhSachNVCCServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int maPB = Integer.parseInt(request.getParameter("tenPB"));
        int thang = Integer.parseInt(request.getParameter("thang"));
        int nam = Integer.parseInt(request.getParameter("nam"));

        DanhSachCCDAO ccd = new DanhSachCCDAO();
        List<DanhSachNVCC> lcc = ccd.getDanhSachNVCCAll(maPB, thang, nam);

        DanhSachPBDAO pbdao = new DanhSachPBDAO();
        DanhSachPB pb = pbdao.getDanhSachTenPBbyId(maPB);
        String tenPB = pb.getTenPB();

        HttpSession session = request.getSession();
        session.setAttribute("DanhSachNVCC", lcc);

        session.setAttribute("ThangCC", thang);
        session.setAttribute("NamCC", nam);
        session.setAttribute("TenPBHienThi", tenPB);

        request.getRequestDispatcher("DanhSachCC.jsp").forward(request, response);
    }

	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
