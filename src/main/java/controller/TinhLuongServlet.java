package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Luong;

import java.io.IOException;
import java.util.List;

import dal.LuongDAO;

/**
 * Servlet implementation class TinhLuongServlet
 */
@WebServlet("/TinhLuongServlet")
public class TinhLuongServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TinhLuongServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int maPB = Integer.parseInt(request.getParameter("tenPB"));
        int thang = Integer.parseInt(request.getParameter("thang"));
        int nam = Integer.parseInt(request.getParameter("nam"));
		HttpSession session = request.getSession();
		LuongDAO ld = new LuongDAO();
        List<Luong> lng = ld.getTinhLuong(maPB, thang, nam);
        session.setAttribute("TinhLuong", lng);
        session.setAttribute("thangluong", thang);
        session.setAttribute("namluong", nam);

        if (!lng.isEmpty()) {
            session.setAttribute("phongbanluong", lng.get(0).getDanhSachPB());
        } else {
            session.setAttribute("phongbanluong", null);
        }

        request.getRequestDispatcher("TinhLuong.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
