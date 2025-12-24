<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.sql.*"%>
<!-- Import JDBC classes -->
<%@ page import="dal.KetNoi"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">

<head>
<meta charset="utf-8">
<meta content="width=device-width, initial-scale=1.0" name="viewport">

<title>Test</title>
<meta content="" name="description">
<meta content="" name="keywords">
<%@include file="link.jsp"%>
<script type="text/javascript">
	function doDelete(id, hoten) {
		if (confirm("Bạn có chắc chắn muốn xóa hồ sơ "
				+ hoten
				+ " khỏi hệ thống không? Toàn bộ dữ liệu liên quan đến nhân viên sẽ bị xóa!!!")) {
			window.location = "XoaNVServlet?id=" + id;
		}
	}
</script>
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
					<h3 class="mb-0">Danh sách nhân viên nghỉ việc, về hưu,...</h3>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light rounded p-4">
				<section class="section">
					<div class="row">
						<div class="col-lg-12">
							<div class="card">
								<div class="card-body">
									<h5 class="card-title" style="text-align: center;">Danh
										sách nhân viên</h5>
									<table class="table datatable">
										<thead style="text-align: center;">
											<tr>
												<th>STT</th>
												<th>Họ tên</th>
												<th>Ngày sinh</th>
												<th>Giới tính</th>
												<th>Địa chỉ</th>
												<th>Số điện thoại</th>
												<th>Email</th>
												<th>Lý do lưu trữ</th>
												<th>Tùy chọn</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach items="${sessionScope.HSLT}" var="item"
												varStatus="status">
												<tr>
													<td>${status.index + 1}</td>
													<td>${item.hoTenNV}</td>
													<td>${item.ngaySinh}</td>
													<td>${item.gioiTinh}</td>
													<td>${item.diaChi}</td>
													<td>${item.soDT}</td>
													<td>${item.email}</td>
													<td>${item.lyDo}</td>
													<td><a href="#"
														style="color: blue;"> <i class="fas fa-plus"></i>
													</a> </a> &nbsp; <a href="#"
														style="color: red;"> <i class="fas fa-trash-alt"></i>
													</a></td>

												</tr>
											</c:forEach>
										</tbody>
									</table>
									<br>
									<div>
										<a href="ThemMoiNV.jsp"
											class="btn btn-primary btn-round ms-auto"> <i
											class="fa fa-plus"></i> Thêm mới nhân viên
										</a>
									</div>
								</div>
							</div>

						</div>
					</div>
				</section>
			</div>
		</div>
		<%@include file="Footer.jsp"%>
	</div>
	<a href="#"
		class="back-to-top d-flex align-items-center justify-content-center"><i
		class="bi bi-arrow-up-short"></i></a>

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
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.0/dist/js/bootstrap.bundle.min.js"></script>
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