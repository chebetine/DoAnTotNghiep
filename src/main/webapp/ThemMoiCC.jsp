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
<title>Chấm công nhân viên</title>
<%@include file="link.jsp"%>
</head>
<body>
	<%@include file="Header.jsp"%>
	<div class="content">
		<%@include file="Menu.jsp"%>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light text-center rounded p-4">
				<div>
					<h4 style='text-align: center'>Danh sách chấm công</h4>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<form action="ThemMoiCCServlet" method="GET">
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
								id="largeSelectThang" style="min-width: 100px;">
								<option value="All"></option>
								<%
								for (int i = 1; i <= 12; i++) {
									String selected = (i == currentMonth) ? "selected" : "";
								%>
								<option value="<%=i%>" <%=selected%>><%=i%></option>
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
								id="largeSelectNam" style="min-width: 150px;">
								<option value="All"></option>
								<%
								for (int i = currentYear - 5; i <= currentYear + 5; i++) {
									String selected = (i == currentYear) ? "selected" : "";
								%>
								<option value="<%=i%>" <%=selected%>><%=i%></option>
								<%
								}
								%>
							</select>
						</div>
						<div class="form-group d-flex flex-column align-items-start me-3">
							<label for="inputPB">Phòng ban: </label> <select
								class="form-select form-select-sm" name="tenPB" id="inputPB">
								<c:forEach items="${sessionScope.TenPBCC}" var="item">
									<option value="${item.maPB}"
										<c:if test="${sessionScope.tenpbcc != null && sessionScope.tenpbcc.maPB == item.maPB}">selected</c:if>>
										${item.tenPB}</option>
								</c:forEach>
							</select>
						</div>

						<div class="ms-auto">
							<button type="submit" class="btn btn-primary btn-round btn-sm">Xem</button>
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
				Chấm công tháng ${sessionScope.thangcc} / ${sessionScope.namcc}
				<form action="ThemMoiCCServlet" method="POST">
					<div class="table-responsive">
						<table
							class="table text-start align-middle table-bordered table-hover mb-0">
							<thead style="text-align: center;">
								<tr>
									<th>STT</th>
									<th>Mã nhân viên</th>
									<th>Số buổi làm</th>
									<th>Số buổi đi muộn</th>
									<th>Số ngày tăng ca</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${sessionScope.dsChamCong}" var="item"
									varStatus="st">
									<tr>
										<td>${st.index + 1}</td>
										<td>${item.nhanVienPB.nhanVien.hoTenNV}</td>
										<td>${item.chamCong.soBuoi}</td>
										<td>${item.chamCong.soBuoiDiMuon}</td>
										<td>${item.chamCong.soNgayTangCa}</td>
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