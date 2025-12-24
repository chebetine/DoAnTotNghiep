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
<meta charset="utf-8">
<title>QUẢN LÝ NHÂN SỰ</title>
<meta content="width=device-width, initial-scale=1.0" name="viewport">
<meta content="" name="keywords">
<meta content="" name="description">
<%@ include file="link.jsp"%>
<style>
table, th, td {
	border: 1px solid black;
	border-collapse: collapse;
}
</style>
</head>
<body>
	<%@include file="Header.jsp"%>
	<div class="content">
		<%@include file="Menu.jsp"%>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light text-center rounded p-4">
				<div>
					<h4 style='text-align: center'>Danh sách xếp loại</h4>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<form action="DanhSachXLServlet">
				<div
					class="bg-light rounded p-4 d-flex align-items-center justify-content-between flex-wrap">
					<div class="d-flex flex-wrap align-items-center">
						<h4 class="card-title me-5">Tùy chọn:</h4>
						<div class="form-group d-flex flex-column align-items-start me-3">
							<label for="largeSelectThang" class="form-label">Tháng: </label>
							<select name="thang" class="form-select form-control-lg"
								id="largeSelectThang" style="min-width: 100px;">
								<%
								int currentMonth = java.util.Calendar.getInstance().get(java.util.Calendar.MONTH) + 1; // Lấy tháng hiện tại
								out.println("<option value='All'></option>");
								for (int i = 1; i <= 12; i++) {
									if (i == currentMonth) {
										out.println("<option value='" + i + "' selected>" + i + "</option>");
									} else {
										out.println("<option value='" + i + "'>" + i + "</option>");
									}
								}
								%>
							</select>
						</div>
						<div class="form-group d-flex flex-column align-items-start me-3">
							<label for="largeSelectNam" class="form-label">Năm: </label> <select
								name="nam" class="form-select form-control-lg"
								id="largeSelectNam" style="min-width: 150px;">
								<%
								int currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR); // Lấy năm hiện tại
								out.println("<option value='All'></option>");
								for (int i = currentYear - 5; i <= currentYear + 5; i++) {
									if (i == currentYear) {
										out.println("<option value='" + i + "' selected>" + i + "</option>");
									} else {
										out.println("<option value='" + i + "'>" + i + "</option>");
									}
								}
								%>
							</select>
						</div>

						<div class="form-group d-flex flex-column align-items-start me-3">
							<label for="inputEmail3" class="form-label">Phòng ban: </label> <select
								class="form-select form-control-lg" name="tenPB">
								<option value='"All"'></option>
								<c:forEach items="${sessionScope.TenPBXL}" var="item">
									<option value="${item.maPB}">${item.tenPB}</option>
								</c:forEach>
							</select>
						</div>

						<!-- Nút "Xem" -->
						<div class="ms-auto">
							<button type="submit" class="btn btn-primary btn-round">Xem</button>
						</div>
					</div>
					<a href="ThemMoiXL.jsp" class="btn btn-primary btn-round"> <i
						class="fa fa-plus"></i> Tạo xếp loại
					</a>
				</div>

			</form>
		</div>
		<div class="container-fluid pt-4 px-4">

			<div class="bg-light rounded p-4">
				<h5 style="text-align: center;">Danh sách xếp loại tháng
					${sessionScope.thang_xl} năm ${sessionScope.nam_xl} của phong ban
					${sessionScope.TenPB_xl.tenPB}</h5>
				<br>
				<div class="table-responsive">
					<table class="table text-start align-middle table-hover mb-0">
						<thead style="text-align: center;">
							<tr>
								<th>STT</th>
								<th>Họ tên</th>
								<th>Chức vụ</th>
								<th>Điểm chấm công</th>
								<th>Hiệu suất làm việc</th>
								<th>Thái độ làm việc</th>
								<th>Kỹ năng làm việc</th>
								<th>Xếp loại</th>
								<th>Tùy chọn</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${sessionScope.DanhSachXL}" var="item"
								varStatus="status">
								<tr>
									<td style="text-align: center;">${status.index + 1}</td>
									<td>${item.chamCongNV.nhanVienPB.nhanVien.hoTenNV}</td>
									<td style="text-align: center;">${item.chamCongNV.nhanVienPB.chucVu.tenCV}</td>
									<td style="text-align: center;">${item.chamCongNV.chamCong.diemTong}</td>
									<td style="text-align: center;">${item.danhSachXL.hieuSuat}</td>
									<td style="text-align: center;">${item.danhSachXL.thaiDo}</td>
									<td style="text-align: center;">${item.danhSachXL.kyNang}</td>
									<td style="text-align: center;">${item.danhSachXL.xepLoai}</td>
									<td><a href="#"
										style="color: green;"> <i class="fas fa-edit"></i>
									</a> &nbsp; <a href="#"
										style="color: red;"> <i class="fas fa-trash-alt"></i>
									</a></td>
								</tr>
							</c:forEach>

						</tbody>
					</table>
				</div>
			</div>
		</div>
		<%@include file="Footer.jsp"%>
	</div>
	<%@include file="script.jsp"%>
</body>
</html>