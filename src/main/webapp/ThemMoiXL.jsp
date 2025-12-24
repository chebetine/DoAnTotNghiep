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
<title>Xếp loại nhân viên</title>
<%@include file="link.jsp"%>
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
			<form action="ThemMoiXLServlet" method="GET">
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
								<option value='0'></option>
								<c:forEach items="${sessionScope.PhongBan}" var="item">
									<option value="${item.maPB}">${item.tenPB}</option>
								</c:forEach>
							</select>
						</div>
						<div class="ms-auto">
							<button type="submit" class="btn btn-primary btn-round">Hiển
								thị</button>
						</div>
					</div>
				</div>

			</form>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light rounded p-4">
				<br>
				<c:if test="${not empty sessionScope.ThongBao}">
					<div class="alert alert-warning">${sessionScope.ThongBao}</div>
				</c:if>
				Xếp loại tháng ${sessionScope.thangxl} / ${sessionScope.namxl}
				<form action="ThemMoiXLServlet" method="POST">
					<div class="table-responsive">
						<table
							class="table text-start align-middle table-bordered table-hover mb-0">
							<thead style="text-align: center;">
								<tr>
									<th>STT</th>
									<th>Họ tên</th>
									<th>Chức vụ</th>
									<th>Hiệu suất làm việc</th>
									<th>Thái độ làm việc</th>
									<th>Kỹ năng làm việc</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${sessionScope.ChamCongMoi}" var="item"
									varStatus="status">
									<tr>
										<td>${status.index + 1}</td>
										<td style="text-align: center;">${item.nhanVien.hoTenNV}</td>
										<td>${item.chucVu.tenCV}</td>
										<td><input type="number"
											name="hieuSuat_${item.nhanVien.maNV}" value="0" min="0"
											class="form-control" /></td>
										<td><input type="number"
											name="thaiDo_${item.nhanVien.maNV}" value="0" min="0"
											class="form-control" /></td>
										<td><input type="number"
											name="kyNang_${item.nhanVien.maNV}" value="0" min="0"
											class="form-control" /></td> 
										<td><input type="hidden" name="thang"
											value="${sessionScope.thangcc}" /></td>
										<td><input type="hidden" name="nam"
											value="${sessionScope.namcc}" /></td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
						<br>
					</div>
					<div class="ms-auto">
						<button type="submit" class="btn btn-primary btn-round">Lưu</button>
					</div>
				</form>
			</div>

		</div>
		<%@include file="Footer.jsp"%>
	</div>
	<%@include file="script.jsp"%>
</body>
</html>