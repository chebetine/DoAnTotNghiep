package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.DanhSachL;
import model.Luong;
import model.NhaVienPhongBan;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import dal.DanhSachNVDAO;
import dal.LuongDAO;

/**
 * Servlet implementation class DanhSachLServlet
 */
@WebServlet("/DanhSachLServlet")
public class DanhSachLServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DanhSachLServlet() {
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
        List<Luong> lng = ld.getDanhSachLAll(maPB, thang, nam);
        session.setAttribute("Luong", lng);
        session.setAttribute("thangluong", thang);
        session.setAttribute("namluong", nam);

        if (!lng.isEmpty()) {
            session.setAttribute("phongbanluong", lng.get(0).getDanhSachPB());
        } else {
            session.setAttribute("phongbanluong", null);
        }

        request.getRequestDispatcher("DanhSachL.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    request.setCharacterEncoding("UTF-8");
	    HttpSession session = request.getSession();

	    String[] maCCs = request.getParameterValues("maCC");
	    String thangStr = request.getParameter("thang");
	    String namStr = request.getParameter("nam");

	    if (maCCs == null || maCCs.length == 0) {
	        session.setAttribute("ThongBao", "Không có dữ liệu lương để duyệt.");
	        response.sendRedirect("DanhSachL.jsp");
	        return;
	    }

	    LuongDAO dao = new LuongDAO();
	    int inserted = 0;

	    for (String maCCStr : maCCs) {
	        try {
	            int maCC = Integer.parseInt(maCCStr);

	            if (dao.daTinhLuong(maCC)) {
	                System.out.println("MaCC " + maCC + " đã tồn tại -> bỏ qua!");
	                session.setAttribute("ThongBao", "Tháng này đã được duyệt trước đó rồi!!!");
	                continue; 
	            }

	            String keyCoBan = "luongCoBan_" + maCC;
	            String keyLamThem = "luongLamThem_" + maCC;
	            String keyPhuCap = "phuCap_" + maCC;
	            String keyKhauTru = "khauTru_" + maCC;
	            String keyNet = "luongNet_" + maCC;

	            String vCoBan = request.getParameter(keyCoBan);
	            String vLamThem = request.getParameter(keyLamThem);
	            String vPhuCap = request.getParameter(keyPhuCap);
	            String vKhauTru = request.getParameter(keyKhauTru);
	            String vNet = request.getParameter(keyNet);

	            BigDecimal luongCoBan = (vCoBan == null || vCoBan.isEmpty()) ? BigDecimal.ZERO : new BigDecimal(vCoBan);
	            BigDecimal luongLamThem = (vLamThem == null || vLamThem.isEmpty()) ? BigDecimal.ZERO : new BigDecimal(vLamThem);
	            BigDecimal phuCap = (vPhuCap == null || vPhuCap.isEmpty()) ? BigDecimal.ZERO : new BigDecimal(vPhuCap);
	            BigDecimal khauTru = (vKhauTru == null || vKhauTru.isEmpty()) ? BigDecimal.ZERO : new BigDecimal(vKhauTru);
	            BigDecimal luongNet = (vNet == null || vNet.isEmpty()) ? BigDecimal.ZERO : new BigDecimal(vNet);

	            boolean ok = dao.insertLuong(maCC, luongCoBan, luongLamThem, phuCap, khauTru, luongNet, "DaDuyet");
	            if (ok) inserted++;
	            session.setAttribute("ThongBao", "Duyệt lương xong!!");

	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    }

	    
	    response.sendRedirect("DanhSachL.jsp");
	}



}
