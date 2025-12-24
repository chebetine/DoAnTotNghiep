<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.sql.*"%>
<!-- Import JDBC classes -->
<%@ page import="dal.KetNoi"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Tính lương</title>
<%@include file="link.jsp"%>
</head>
<body>
	<%@include file="Header.jsp"%>
	<div class="content">
		<%@include file="Menu.jsp"%>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light text-center rounded p-4">
				<div>
					<h4 style='text-align: center'>Tính lương</h4>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<form action="TinhLuongServlet" method="GET">
				<div class="bg-light rounded p-4 position-relative">
					<div class="d-flex flex-wrap align-items-center">
						<h4 class="card-title me-5">Tùy chọn:</h4>

						<div class="form-group d-flex flex-column align-items-start me-3">
							<label class="form-label">Tháng:</label> <select name="thang"
								class="form-select form-control-lg" style="min-width: 100px;">
								<%
								int currentMonth = java.util.Calendar.getInstance().get(java.util.Calendar.MONTH) + 1;
								out.println("<option value='All'></option>");
								for (int i = 1; i <= 12; i++) {
									if (i == currentMonth)
										out.println("<option value='" + i + "' selected>" + i + "</option>");
									else
										out.println("<option value='" + i + "'>" + i + "</option>");
								}
								%>
							</select>
						</div>

						<div class="form-group d-flex flex-column align-items-start me-3">
							<label class="form-label">Năm:</label> <select name="nam"
								class="form-select form-control-lg" style="min-width: 150px;">
								<%
								int currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
								out.println("<option value='All'></option>");
								for (int i = currentYear - 5; i <= currentYear + 5; i++) {
									if (i == currentYear)
										out.println("<option value='" + i + "' selected>" + i + "</option>");
									else
										out.println("<option value='" + i + "'>" + i + "</option>");
								}
								%>
							</select>
						</div>

						<div class="form-group d-flex flex-column align-items-start me-3">
							<label class="form-label">Phòng ban:</label> <select
								class="form-select form-control-lg" name="tenPB">
								<option value="0"></option>
								<c:forEach items="${sessionScope.TenPBCC}" var="item">
									<option value="${item.maPB}">${item.tenPB}</option>
								</c:forEach>
							</select>
						</div>

						<button type="submit" class="btn btn-primary btn-round ms-3">
							Tính lương</button>
					</div>
					<a href="DonGiaServlet" class="btn btn-success btn-round btn-sm"
						style="position: absolute; right: 1cm; bottom: 1cm;"> Quản lý
						đơn giá </a>

				</div>
			</form>

		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light rounded p-4">
				<br>
				<c:if test="${not empty sessionScope.ThongBao}">
					<div class="alert alert-warning">${sessionScope.ThongBao}</div>
				</c:if>
				<h5 style="text-align: center;">Danh sách lương
					${sessionScope.thangluong} / ${sessionScope.namluong} của phòng ban
					${sessionScope.phongbanluong.tenPB}</h5>
				<br>
				<div class="table-responsive">
					<form action="DanhSachLServlet" method="post">
						<input type="hidden" name="thang"
							value="${sessionScope.thangluong}"> <input type="hidden"
							name="nam" value="${sessionScope.namluong}"> <input
							type="hidden" name="maPB"
							value="${sessionScope.phongbanluong.maPB}">

						<table class="table text-start align-middle table-hover mb-0">
							<thead style="text-align: center;">
								<tr>
									<th>STT</th>
									<th>Họ tên</th>
									<th>Chức vụ</th>
									<th>Lương cơ bản</th>
									<th>Lương làm thêm</th>
									<th>Phụ cấp</th>
									<th>Khấu trừ</th>
									<th>Lương NET</th>
									<th>Trạng thái</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${sessionScope.TinhLuong}" var="item"
									varStatus="status">
									<tr>
										<td style="text-align: center;">${status.index + 1}</td>
										<td>${item.danhSachNV.hoTenNV}</td>
										<td style="text-align: center;">${item.danhSachCV.tenCV}</td>
										<input type="hidden" name="maCC"
											value="${item.danhSachL.maCC}">

										<td style="text-align: center;">
											${item.danhSachL.luongCoBan} <input type="hidden"
											id="luongCoBan_${item.danhSachL.maCC}"
											name="luongCoBan_${item.danhSachL.maCC}"
											value="${item.danhSachL.luongCoBan}">
										</td>

										<td style="text-align: center;">
											${item.danhSachL.luongLamThem} <input type="hidden"
											id="luongLamThem_${item.danhSachL.maCC}"
											name="luongLamThem_${item.danhSachL.maCC}"
											value="${item.danhSachL.luongLamThem}">
										</td>

										<td style="text-align: center;"><input type="number"
											class="form-control form-control-sm"
											id="phuCap_${item.danhSachL.maCC}"
											name="phuCap_${item.danhSachL.maCC}"
											value="${item.danhSachL.phuCap}"
											oninput="tinhNet(${item.danhSachL.maCC})"></td>

										<td style="text-align: center;"><input type="number"
											class="form-control form-control-sm"
											id="khauTru_${item.danhSachL.maCC}"
											name="khauTru_${item.danhSachL.maCC}"
											value="${item.danhSachL.khauTru}"
											oninput="tinhNet(${item.danhSachL.maCC})"></td>

										<td style="text-align: center;"><input type="number"
											class="form-control form-control-sm"
											id="luongNet_${item.danhSachL.maCC}"
											name="luongNet_${item.danhSachL.maCC}"
											value="${item.danhSachL.luongNet}" readonly></td>

										<td style="text-align: center;">${item.danhSachL.trangThai}</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>

						<br>
						<button type="submit" class="btn btn-primary btn-sm">Duyệt</button>
					</form>
				</div>
			</div>

		</div>
		<%@include file="Footer.jsp"%>
	</div>
	<%@include file="script.jsp"%>
	<script>
function tinhNet(maNV) {
    let luongCoBan = parseFloat(document.getElementById("luongCoBan_" + maNV)?.value || 0);
    let luongLamThem = parseFloat(document.getElementById("luongLamThem_" + maNV)?.value || 0);
    let phuCap = parseFloat(document.getElementById("phuCap_" + maNV)?.value || 0);
    let khauTru = parseFloat(document.getElementById("khauTru_" + maNV)?.value || 0);

    let luongNet = luongCoBan + luongLamThem + phuCap - khauTru;

    document.getElementById("luongNet_" + maNV).value = luongNet;
}
</script>

</body>
</html>