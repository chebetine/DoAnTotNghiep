package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.ChiTietPB;

import java.io.IOException;
import java.util.List;

import dal.ChiTietPBDAO;

/**
 * Servlet implementation class ChiTietPBServlet
 */
@WebServlet("/ChiTietPBServlet")
public class ChiTietPBServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ChiTietPBServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String maPBParam = request.getParameter("MaPB");
        if (maPBParam == null || maPBParam.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Department ID is missing.");
            return;
        }

        int maPB;
        try {
            maPB = Integer.parseInt(maPBParam);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid Department ID.");
            return;
        }

        ChiTietPBDAO nvd = new ChiTietPBDAO();
        String tenPB = nvd.getTenPhongBan(maPB); 
        List<ChiTietPB> list1 = nvd.getChiTietPB(maPB, 1);
        List<ChiTietPB> list2 = nvd.getChiTietPB(maPB, 2);

        request.setAttribute("tenPB", tenPB);      
        request.setAttribute("maPB", maPB);
        request.setAttribute("NhanVien", list2);
        request.setAttribute("QuanLy", list1);
        request.getRequestDispatcher ("ChiTietPB.jsp").forward(request, response);
    }



	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
