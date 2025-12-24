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
<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
<%@include file="link.jsp"%>
</head>
<body>
	<%@include file="Header.jsp"%>
	<div class="content">
		<%@include file="Menu.jsp"%>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light text-center rounded p-4">
				<div>
					<h4 style='text-align: center'>Thống kê của hệ thống quản lý
						nhân sự!</h4>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div
				class="bg-light rounded p-4 d-flex align-items-center justify-content-between flex-wrap">
				<div class="d-flex flex-wrap align-items-center">
					<h4 class="card-title me-5">Phòng ban</h4>
					<form action="ThongKeServlet" class="d-flex">
						<div class="form-group d-flex flex-column align-items-start me-3">
							<select class="form-select form-control-lg" name="tenPB">
								<option value="0">Toàn bộ nhân sự</option>
								<c:forEach items="${sessionScope.PhongBan}" var="item">
									<option value="${item.maPB}">${item.tenPB}</option>
								</c:forEach>
							</select>
						</div>
						<h4 class="card-title me-5">Năm</h4>
						<div class="form-group d-flex flex-column align-items-start me-3">
							<select name="nam" class="form-select form-control-lg"
								id="largeSelectNam" style="min-width: 150px;">
								<option value='2024'></option>
								<%
								int currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
								for (int i = currentYear - 5; i <= currentYear + 5; i++) {
									out.println("<option value='" + i + "'>" + i + "</option>");
								}
								%>
							</select>
						</div>
						<button type="submit" class="btn btn-primary btn-round ms-auto">Xem</button>
					</form>
					<h4 class="card-title me-5" style="margin-left: 3cm;">Số lượng
						nhân sự ${sessionScope.thongkepb.tenPB}: ${sessionScope.SL}</h4>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="d-flex justify-content-between">
				<div class="bg-light text-center rounded p-2" style="width: 49%;">
					<h4>Thống kê chức vụ</h4>
					<div class="form-group d-flex flex-column align-items-start me-3">
						<h6 style="margin-left: 10%;">Tổ trưởng: ${sessionScope.QL}</h6>
						<h6 style="margin-left: 10%;">Nhân viên: ${sessionScope.NV}</h6>
						<div style="width: 49%; margin: auto;">
							<h4>Biểu đồ minh họa</h4>
							<canvas id="chucvu"
								style="max-width: 300px; height: auto; display: block; margin: 0 auto;"></canvas>
						</div>
					</div>
				</div>
				<div class="bg-light text-center rounded p-2" style="width: 49%;">
					<h4>Thống kê giới tính</h4>
					<div class="form-group d-flex flex-column align-items-start me-3">
						<h6 style="margin-left: 10%;">Nam: ${sessionScope.Nam }</h6>
						<h6 style="margin-left: 10%;">Nữ: ${sessionScope.Nu }</h6>
						<div style="width: 49%; margin: auto;">
							<h4>Biểu đồ minh họa</h4>
							<canvas id="gioitinh"
								style="max-width: 300px; height: auto; display: block; margin: 0 auto;"></canvas>
						</div>
					</div>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="d-flex justify-content-between">
				<div class="bg-light text-center rounded p-2" style="width: 50%;">
					<h4>Thống kê độ tuổi</h4>
					<div class="form-group d-flex flex-column align-items-start me-3"
						style="margin-left: 10%;">
						<h6>Từ dưới 18: ${sessionScope.U18 }</h6>
						<h6>Từ 18 đến 25: ${sessionScope.U25 }</h6>
						<h6>Từ 26 đến 35: ${sessionScope.U35 }</h6>
						<h6>Từ 36 đến 50: ${sessionScope.U50 }</h6>
						<h6>Ngoài 50: ${sessionScope.Tren50 }</h6>
					</div>
				</div>
				<div class="bg-light text-center rounded p-2"
					style="width: 50%; height: 300px; overflow: hidden;">
					<h4>Biểu đồ minh họa</h4>
					<canvas id="dotuoi"
						style="width: 100%; height: 100%; display: block; margin: 0 auto;"></canvas>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="d-flex justify-content-between">
				<div class="bg-light text-center rounded p-2"
					style="width: 50%; height: 300px; overflow: hidden;">
					<h4>Biểu đồ minh họa</h4>
					<canvas id="lamthem"
						style="width: 100%; height: 100%; display: block; margin: 0 auto;"></canvas>
				</div>
				<div class="bg-light text-center rounded p-2" style="width: 50%;">
					<h4>Thống kê làm thêm</h4>
					<div class="form-group d-flex flex-column align-items-start me-3"
						style="margin-left: 10%;">
						<h6>Dưới 20 tiếng:${sessionScope.h20 }</h6>
						<h6>Từ 20 đến 40 tiếng: ${sessionScope.h40 }</h6>
						<h6>Từ 40 đến 60 tiếng: ${sessionScope.h60 }</h6>
						<h6>Từ 60 đến 80 tiếng: ${sessionScope.h80 }</h6>
						<h6>Trên 80 tiếng: ${sessionScope.trenh80 }</h6>
					</div>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light text-center rounded p-2"
				style="width: 100%; height: 300px; overflow: hidden;">
				<h4>Biểu đồ mức lương trung bình trong năm ${sessionScope.NamPB}</h4>
				<canvas id="luong"
					style="width: 100%; height: 100%; display: block; margin: 0 auto;"></canvas>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light text-center rounded p-2"
				style="width: 100%; height: 300px; overflow: hidden;">
				<h4>Biểu đồ xếp loại nhân viên trong năm ${sessionScope.NamPB}</h4>
				<canvas id="xeploai"
					style="width: 100%; height: 100%; display: block; margin: 0 auto;"></canvas>
			</div>
		</div>
		<%@include file="Footer.jsp"%>
	</div>
	<%@include file="script.jsp"%>
</body>
</html>