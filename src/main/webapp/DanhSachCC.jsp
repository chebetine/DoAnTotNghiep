<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.sql.*"%>
<%@ page import="dal.KetNoi"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Chấm công nhân viên</title>
<%@include file="link.jsp"%>
<style>
table, th, td {
	border: 1px solid #ddd;
	border-collapse: collapse;
}

table thead th {
	background-color: #007bff;
	color: white;
	text-align: center;
}

table tbody td {
	text-align: center;
	vertical-align: middle;
}

table tbody tr:hover {
	background-color: #f1f1f1;
}

.form-group label {
	font-weight: bold;
}

.btn-round {
	border-radius: 50px;
}
</style>
</head>
<body>
	<%@include file="Header.jsp"%>
	<div class="content">
		<%@include file="Menu.jsp"%>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light text-center rounded p-4">
				<h4>Danh sách chấm công</h4>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<form action="DanhSachNVCCServlet">
				<div
					class="bg-light rounded p-4 d-flex align-items-center justify-content-between flex-wrap">
					<div class="d-flex flex-wrap align-items-center">
						<h5 class="me-4">Tùy chọn:</h5>
						<div class="form-group d-flex flex-column align-items-start me-3">
							<label for="largeSelectThang">Tháng: </label>

							<%
							int currentMonth = java.util.Calendar.getInstance().get(java.util.Calendar.MONTH) + 1;
							%>

							<select name="thang" class="form-select form-select-sm"
								id="largeSelectThang">
								<%
								for (int i = 1; i <= 12; i++) {
								%>
								<option value="<%=i%>"
									<%=(i == currentMonth ? "selected" : "")%>>
									<%=i%>
								</option>
								<%
								}
								%>
							</select>
						</div>
						<div class="form-group d-flex flex-column align-items-start me-3">
							<label for="largeSelectNam">Năm: </label>

							<%
							int currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
							%>

							<select name="nam" class="form-select form-select-sm"
								id="largeSelectNam">
								<%
								for (int i = currentYear - 5; i <= currentYear + 5; i++) {
								%>
								<option value="<%=i%>"
									<%=(i == currentYear ? "selected" : "")%>>
									<%=i%>
								</option>
								<%
								}
								%>
							</select>
						</div>
						<div class="form-group d-flex flex-column align-items-start me-3">
							<label for="inputPB">Phòng ban: </label> <select
								class="form-select form-select-sm" name="tenPB" id="inputPB">
								<c:forEach items="${sessionScope.TenPBCC}" var="item">
									<option value="${item.maPB}">${item.tenPB}</option>
								</c:forEach>
							</select>
						</div>
						<div class="ms-auto">
							<button type="submit" class="btn btn-primary btn-round btn-sm">Xem</button>
						</div>
					</div>
					<a href="ThemMoiCC.jsp" class="btn btn-success btn-round btn-sm">
						<i class="fa fa-plus"></i> Thêm mới
					</a>
				</div>
			</form>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light rounded p-4">
				<h5 class="text-center mb-3">Danh sách chấm công Tháng
					${sessionScope.ThangCC} / Năm ${sessionScope.NamCC} : Phòng ban
					${sessionScope.TenPBHienThi}</h5>

				<c:if test="${not empty sessionScope.ThongBao}">
					<div class="alert alert-warning">${sessionScope.ThongBao}</div>
				</c:if>
				<div class="table-responsive">
					<table class="table text-start align-middle table-hover mb-0">
						<thead style="text-align: center;">
							<tr>
								<th>STT</th>
								<th>Họ tên</th>
								<th>Số buổi làm</th>
								<th>Số buổi đi muộn</th>
								<th>Số ngày tăng ca</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${sessionScope.DanhSachNVCC}" var="item"
								varStatus="status">
								<tr>
									<td>${status.index + 1}</td>
									<td>${item.danhSachNV.hoTenNV}</td>
									<td>${item.danhSachCC.soBuoi}</td>
									<td>${item.danhSachCC.soBuoiDiMuon}</td>
									<td>${item.danhSachCC.soNgayTangCa}</td>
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