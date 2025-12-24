package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.DanhSachPB;
import model.NhaVienPhongBan;

import java.io.IOException;
import java.util.List;

import dal.DanhSachNVDAO;
import dal.DanhSachPBDAO;

/**
 * Servlet implementation class DanhSachNVServlet
 */
@WebServlet("/DanhSachNVServlet")
public class DanhSachNVServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DanhSachNVServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        if (session.getAttribute("TenPBCC") == null) {
            DanhSachPBDAO pbdao = new DanhSachPBDAO();
            List<DanhSachPB> listPB = pbdao.getDanhSachPBAll();
            session.setAttribute("TenPBCC", listPB);
            if (!listPB.isEmpty()) {
                session.setAttribute("tenpbcc", listPB.get(0));
                session.setAttribute("PhongBan_Selected", listPB.get(0));
            }
        }
        DanhSachNVDAO nvd = new DanhSachNVDAO();
        List<NhaVienPhongBan> lnv = nvd.getDanhSachNVAll();
        session.setAttribute("NhanVien", lnv);

        request.getRequestDispatcher("DanhSachNV.jsp").forward(request, response);
    }


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
