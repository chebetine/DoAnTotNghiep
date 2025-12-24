package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.ChamCongNV;
import model.DanhSachCC;

import java.io.IOException;
import java.util.List;

import dal.DanhSachCCDAO;

/**
 * Servlet implementation class ThemMoiCCServlet
 */
@WebServlet("/ThemMoiCCServlet")
public class ThemMoiCCServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ThemMoiCCServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int thang = Integer.parseInt(request.getParameter("thang"));
        int nam = Integer.parseInt(request.getParameter("nam"));
        int maPB = 0;
        String tenPB = request.getParameter("tenPB");
        if (tenPB != null && !tenPB.isEmpty()) {
            try {
                maPB = Integer.parseInt(tenPB);
            } catch (NumberFormatException e) {
                maPB = 0;
            }
        }

        DanhSachCCDAO dao = new DanhSachCCDAO();
        List<ChamCongNV> list = dao.tongHopChamCong(maPB, thang, nam);

        request.getSession().setAttribute("dsChamCong", list);
        request.getSession().setAttribute("thangcc", thang);
        request.getSession().setAttribute("namcc", nam);
        request.getSession().setAttribute("MaPBCC", maPB);
        
        response.sendRedirect("ThemMoiCC.jsp");
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
        List<ChamCongNV> list = (List<ChamCongNV>) request.getSession().getAttribute("dsChamCong");

        if (list == null || list.isEmpty()) {
            request.getSession().setAttribute("ThongBao", "Chưa có dữ liệu chấm công để lưu!");
            response.sendRedirect("ThemMoiCC.jsp");
            return;
        }

        DanhSachCCDAO dao = new DanhSachCCDAO();
        boolean coTrung = false;
        for (ChamCongNV ccnv : list) {
            DanhSachCC cc = ccnv.getChamCong();
            if (dao.daTonTai(cc.getMaNV(), cc.getThang(), cc.getNam())) {
                coTrung = true;
                continue;
            }
            dao.luuChamCong(cc);
        }

        int thang = (Integer) request.getSession().getAttribute("thangcc");
        int nam = (Integer) request.getSession().getAttribute("namcc");
        int maPB = (Integer) request.getSession().getAttribute("MaPBCC");

        if (coTrung) {
            request.getSession().setAttribute("ThongBao",
                "Tháng này đã được chấm công, không thể ghi đè dữ liệu!!!");
        } else {
            request.getSession().setAttribute("ThongBao", "Lưu thành công!");
        }

        response.sendRedirect("DanhSachNVCCServlet?thang=" + thang + "&nam=" + nam + "&tenPB=" + maPB);
    }


}
