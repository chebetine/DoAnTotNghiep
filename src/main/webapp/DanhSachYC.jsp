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

<!-- Favicon -->
<%@ include file="link.jsp"%>
</head>
<body>
	<%@include file="Header.jsp"%>
	<div class="content">
		<%@include file="Menu.jsp"%>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light text-center rounded p-4">
				<div>
					<h4 style='text-align: center'>Danh sách các yêu cầu</h4>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light rounded p-4">
				<div style="display: flex;">
					<a href="#" class="btn btn-primary btn-round ms-auto"> <i
						class="fa fa-plus"></i> Tạo yêu cầu
					</a>
				</div>
				<br>
				<div class="table-responsive">
					<table
						class="table datatable">
						<thead style="text-align: center;">
							<tr>
								<th>Ngày yêu cầu</th>
								<th>Loại yêu cầu</th>
								<th>Ngày bắt đầu</th>
								<th>Ngày kết thúc</th>
								<th>Họ tên</th>
								<th>Chức vụ</th>
								<th>Phòng ban</th>
								<th>Số điện thoại</th>
								<th>Trạng thái</th>
								<th>Mô tả</th>
								<th>Phản hồi</th>
								<th>Tùy chọn</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${sessionScope.DanhSachYC}" var="item">
								<tr>
									<td>${item.yeuCau.ngayYC}</td>
									<td style="text-align: center;">${item.yeuCau.loaiYC}</td>
									<td style="text-align: center;">${item.yeuCau.ngayBD}</td>
									<td>${item.yeuCau.ngayKT}</td>
									<td style="text-align: center;">${item.nhanVienPB.nhanVien.hoTenNV}</td>
									<td>${item.nhanVienPB.chucVu.tenCV}</td>
									<td style="text-align: center;">${item.nhanVienPB.phongBan.tenPB}</td>
									<td style="text-align: center;">${item.nhanVienPB.nhanVien.soDT}</td>
									<td>${item.yeuCau.trangThai}</td>
									<td>${item.yeuCau.moTa}</td>
									<td>${item.yeuCau.phanHoi}</td>
									<td><a href="SuaNVServlet?id=${item.yeuCau.maYC}">
											Chỉnh sửa </a> &nbsp; <a
										href="XoaNVServlet?id=${item.yeuCau.maYC}"> Xóa </a></td>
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