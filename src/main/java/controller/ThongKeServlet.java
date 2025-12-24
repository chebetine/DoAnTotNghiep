package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.DanhSachPB;
import model.LuongTB;
import model.ThongKeXL;

import java.io.IOException;
import java.util.List;

import dal.DanhSachPBDAO;
import dal.ThongKeDAO;

/**
 * Servlet implementation class ThongKeServlet
 */
@WebServlet("/ThongKeServlet")
public class ThongKeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ThongKeServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ThongKeDAO tkd = new ThongKeDAO();
		String maPB_s = request.getParameter("tenPB");
		String nam_s = request.getParameter("nam");
		DanhSachPBDAO pbd = new DanhSachPBDAO();
		int maPB = Integer.parseInt(maPB_s);
		int nam = Integer.parseInt(nam_s);
		int SL = 0, Ql = 0, Nv = 0, Nam = 0, Nu = 0, U18 = 0, U25 = 0, U35 = 0, U50 =0, Tren50 =0;
		int h20 = 0, h40 = 0, h60 = 0, h80 = 0, trenh80 = 0;
		LuongTB ltb = null;
		ThongKeXL tkxl =null;
		DanhSachPB TenPB= null;
		String tenPb = "Công ty";
		if(maPB == 0) {
			TenPB = new DanhSachPB(0, tenPb, null, 0, null, null);
			SL = tkd.ThongKeSLAll();
			Ql = tkd.ThongKeQLAll();
			Nv = tkd.ThongKeNVAll();
			Nam = tkd.ThongKeNamAll();
			Nu = tkd.ThongKeNuAll();
			U18 = tkd.ThongKe18All();
			U25 = tkd.ThongKe1825All();
			U35 = tkd.ThongKe2635All();
			U50 = tkd.ThongKe3650All();
			Tren50 = tkd.ThongKe50All();
			h20 = tkd.ThongKe20hAll();
			h40 = tkd.ThongKe40hAll();
			h60 = tkd.ThongKe60hAll();
			h80 = tkd.ThongKe80hAll();
			trenh80 = tkd.ThongKetren80hAll();
			ltb = tkd.getLuongTbThang(nam);
			tkxl =tkd.getThongKeByNam(nam);
		}
		else {
			TenPB = pbd.getDanhSachTenPBbyId(maPB);
			SL = tkd.ThongKeSLPB(maPB);
			Ql = tkd.ThongKeQLPB(maPB);
			Nv = tkd.ThongKeNVPB(maPB);
			Nam = tkd.ThongKeNamPB(maPB);
			Nu = tkd.ThongKeNuPB(maPB);
			U18 = tkd.ThongKe18PB(maPB);
			U25 = tkd.ThongKe1825PB(maPB);
			U35 = tkd.ThongKe2635PB(maPB);
			U50 = tkd.ThongKe3650PB(maPB);
			Tren50 = tkd.ThongKe50PB(maPB);
			h20 = tkd.ThongKe20hPB(maPB);
			h40 = tkd.ThongKe40hPB(maPB);
			h60 = tkd.ThongKe60hPB(maPB);
			h80 = tkd.ThongKe80hPB(maPB);
			trenh80 = tkd.ThongKetren80hPB(maPB);
			ltb = tkd.getLuongTbThang(nam);
			tkxl =tkd.getThongKeByNam(nam);
		}
		HttpSession session = request.getSession();
		session.setAttribute("SL", SL);
		session.setAttribute("QL", Ql);
		session.setAttribute("NV", Nv);
		session.setAttribute("Nam", Nam);
		session.setAttribute("Nu", Nu);
		session.setAttribute("U18", U18);
		session.setAttribute("U25", U25);
		session.setAttribute("U35", U35);
		session.setAttribute("U50", U50);
		session.setAttribute("Tren50", Tren50);
		session.setAttribute("h20", h20);
		session.setAttribute("h40", h40);
		session.setAttribute("h60", h60);
		session.setAttribute("h80", h80);
		session.setAttribute("trenh80", trenh80);
		session.setAttribute("thongkepb", TenPB);
		session.setAttribute("NamPB", nam);
		session.setAttribute("luongtb", ltb);
		session.setAttribute("tkxl", tkxl);
		request.getRequestDispatcher("ThongKe.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
