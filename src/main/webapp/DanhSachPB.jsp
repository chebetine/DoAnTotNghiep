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
<title>Danh sách phòng ban</title>
<meta content="width=device-width, initial-scale=1.0" name="viewport">
<meta content="" name="keywords">
<meta content="" name="description">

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
				<div class="d-flex align-items-center justify-content-between mb-4">
					<h3 class="mb-0">Danh sách phòng do bạn quản lý:</h3>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light rounded p-4">
				<br>
				<div class="table-responsive">
					<table class="table datatable">
						<thead style="text-align: center;">
							<tr>
								<th>STT</th>
								<th>Tên phòng ban</th>
								<th>Ngày tạo</th>
								<th>Người tạo</th>
								<th>Mô tả</th>
								<th>Chi tiết</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${sessionScope.DanhSachPB}" var="item"
								varStatus="status">
								<tr>
									<td style="text-align: center;">${status.index + 1}</td>
									<td style="text-align: center;">${item.tenPB}</td>
									<td style="text-align: center;">${item.ngayTao}</td>
									<td>${item.hoTenNV}</td>
									<td>${item.moTa}</td>
									<td style="text-align: center;"><a
										href="ChiTietPBServlet?MaPB=${item.maPB}" style="color: blue;"
										title="Xem chi tiết"> <i class="fas fa-eye"></i>
									</a> &nbsp; <a href="XoaPBServlet?MaPB=${item.maPB}"
										style="color: red;" title="Xóa phòng ban"> <i
											class="fas fa-trash-alt"></i>
									</a></td>

								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
				<br>
				<div>
					<a href="ThemMoiPB.jsp" class="btn btn-primary btn-round ms-auto">
						<i class="fa fa-plus"></i> Thêm mới phòng ban
					</a>
				</div>
			</div>
		</div>
		<%@include file="Footer.jsp"%>
	</div>
	<%@include file="script.jsp"%>
	<script src="assets/vendor/apexcharts/apexcharts.min.js"></script>
	<script src="assets/vendor/bootstrap/js/bootstrap.bundle.min.js"></script>
	<script src="assets/vendor/chart.js/chart.umd.js"></script>
	<script src="assets/vendor/echarts/echarts.min.js"></script>
	<script src="assets/vendor/quill/quill.min.js"></script>
	<script src="assets/vendor/simple-datatables/simple-datatables.js"></script>
	<script src="assets/vendor/tinymce/tinymce.min.js"></script>
	<script src="assets/vendor/php-email-form/validate.js"></script>
	
	<!-- Template Main JS File -->
	<script src="assets/js/main.js"></script>
	 <script src="https://code.jquery.com/jquery-3.4.1.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.0/dist/js/bootstrap.bundle.min.js"></script>
    <script src="lib/chart/chart.min.js"></script>
    <script src="lib/easing/easing.min.js"></script>
    <script src="lib/waypoints/waypoints.min.js"></script>
    <script src="lib/owlcarousel/owl.carousel.min.js"></script>
    <script src="lib/tempusdominus/js/moment.min.js"></script>
    <script src="lib/tempusdominus/js/moment-timezone.min.js"></script>
    <script src="lib/tempusdominus/js/tempusdominus-bootstrap-4.min.js"></script>

    <!-- Template Javascript -->

    <script src="js/main.js"></script>
</body>
</html>


