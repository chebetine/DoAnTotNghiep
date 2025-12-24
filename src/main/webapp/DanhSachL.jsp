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
<title>Tính lương nhân viên</title>
<%@include file="link.jsp"%>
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
					<h4 style='text-align: center'>Danh sách lương</h4>
					<button id="toggleButton" class="btn btn-primary">Tìm kiếm
					</button>
				</div>
			</div>
		</div>
		<br>

		<div id="toggleContent" style="display: none;">
			<div class="container-fluid pt-4 px-4">
				<form action="DanhSachLServlet">
					<div
						class="bg-light rounded p-4 d-flex align-items-center justify-content-between flex-wrap">
						<div class="d-flex flex-wrap align-items-center">
							<h4 class="card-title me-5">Tùy chọn:</h4>
							<div class="form-group d-flex flex-column align-items-start me-3">
								<label for="largeSelectThang" class="form-label">Tháng:
								</label> <select name="thang" class="form-select form-control-lg"
									id="largeSelectThang" style="min-width: 100px;">
									<option value='1'>1</option>
									<%
									for (int i = 2; i <= 12; i++) {
										out.println("<option value='" + i + "'>" + i + "</option>");
									}
									%>
								</select>
							</div>
							<div class="form-group d-flex flex-column align-items-start me-3">
								<label for="largeSelectNam" class="form-label">Năm: </label> <select
									name="nam" class="form-select form-control-lg"
									id="largeSelectNam" style="min-width: 150px;">
									<option value='2020'>2020</option>
									<%
									int currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
									for (int i = currentYear - 4; i <= currentYear + 5; i++) {
										out.println("<option value='" + i + "'>" + i + "</option>");
									}
									%>
								</select>
							</div>
							<div class="form-group d-flex flex-column align-items-start me-3">
								<label for="inputEmail3" class="form-label">Phòng ban: </label>
								<select class="form-select form-control-lg" name="tenPB">
									<option value='"All"'></option>
									<c:forEach items="${sessionScope.TenPBCC}" var="item">
									<option value="${item.maPB}">${item.tenPB}</option>
								</c:forEach>
								</select>
							</div>
							<div class="ms-auto">
								<button type="submit" class="btn btn-primary btn-round">Xem</button>
							</div>
						</div>
						<a href="TinhLuong.jsp" class="btn btn-primary btn-round"> <i
							class="fa fa-plus"></i> Tính lương
						</a>
					</div>

				</form>
			</div>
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
							<c:forEach items="${sessionScope.Luong}" var="item"
								varStatus="status">
								<tr>
									<td style="text-align: center;">${status.index + 1}</td>
									<td>${item.danhSachNV.hoTenNV}</td>
									<td style="text-align: center;">${item.danhSachCV.tenCV}</td>
									<td style="text-align: center;">${item.danhSachL.luongCoBan}</td>
									<td style="text-align: center;">${item.danhSachL.luongLamThem}</td>
									<td style="text-align: center;">${item.danhSachL.phuCap}</td>
									<td style="text-align: center;">${item.danhSachL.khauTru}</td>
									<td style="text-align: center;">${item.danhSachL.luongNet}</td>
									<td style="text-align: center;">${item.danhSachL.trangThai}</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>

					<br>
				</div>
			</div>
		</div>
		<%@include file="Footer.jsp"%>
	</div>
	<%@include file="script.jsp"%>
	<script>
		document.getElementById("toggleButton").addEventListener(
				"click",
				function() {
					var content = document.getElementById("toggleContent");
					if (content.style.display === "none"
							|| content.style.display === "") {
						content.style.display = "block"; // Hiện nội dung
					} else {
						content.style.display = "none"; // Ẩn nội dung
					}
				});
	</script>
</body>
</html>