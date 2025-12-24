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
<title>Chi tiết phòng ban</title>
<meta content="width=device-width, initial-scale=1.0" name="viewport">
<meta content="" name="keywords">
<meta content="" name="description">

<link href="img/favicon.ico" rel="icon">

<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com">
<link
	href="https://fonts.googleapis.com/css2?family=Heebo:wght@400;500;600;700&display=swap"
	rel="stylesheet">

<link
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.10.0/css/all.min.css"
	rel="stylesheet">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.4.1/font/bootstrap-icons.css"
	rel="stylesheet">

<link href="lib/owlcarousel/assets/owl.carousel.min.css"
	rel="stylesheet">
<link href="lib/tempusdominus/css/tempusdominus-bootstrap-4.min.css"
	rel="stylesheet" />

<link href="css/bootstrap.min.css" rel="stylesheet">

<link href="css/style.css" rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
<link rel="stylesheet"
	href="https://stackpath.bootstrapcdn.com/bootstrap/5.1.3/css/bootstrap.min.css">
</head>
<body>
	<%@include file="Header.jsp"%>
	<div class="content">
		<%@include file="Menu.jsp"%>
		<div class="navbar">
			<a href="DanhSachPBServlet" class="btn btn-success btn-round ms-auto"
				style="background-color: #90EE90; border-color: #90EE90;"> <i
				class="fa fa-arrow-left"></i> Quay lại
			</a>
		</div>

		<div class="container-fluid pt-4 px-4">
			<div class="bg-light rounded p-4">
				<div class=" align-items-center  justify-content-between mb-4">
					<h3 class="mb-0" style="text-align: center;">Danh sách phòng
						${tenPB}</h3>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light rounded p-4">
				<br>
				<h5 class="mb-0">Danh sách quản lý</h5>
				<br>
				<div class="table-responsive">
					<table
						class="table text-start align-middle table-bordered table-hover mb-0">
						<thead style="text-align: center;">
							<tr>
								<th>Họ tên</th>
								<th>Ngày sinh</th>
								<th>Giới tính</th>
								<th>Địa chỉ</th>
								<th>Số điện thoại</th>
								<th>Email</th>
								<th>Tùy chọn</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${QuanLy}" var="list1">
								<tr>
									<td>${list1.hoTenNV}</td>
									<td style="text-align: center;">${list1.ngaySinh}</td>
									<td style="text-align: center;">${list1.gioiTinh}</td>
									<td style="text-align: center;">${list1.diaChi}</td>
									<td style="text-align: center;">${list1.soDT}</td>
									<td>${list1.email}</td>
									<td style="text-align: center;"></a> &nbsp; <a href="#"
										style="color: red;" title="Xóa nhân viên phòng ban"> <i
											class="fas fa-trash-alt"></i>
									</a></td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
				<br>
				<div>
					<a href="DanhSachNVnoPBServlet?MaCV=1"
						class="btn btn-primary btn-round ms-auto" data-bs-toggle="modal"
						data-bs-target="#modalThemNhanVien"> <i class="fa fa-plus"></i>
						Thêm quản lý
					</a>
				</div>
				<br>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light rounded p-4">
				<h5 class="mb-0">Danh sách thành viên</h5>
				<br>
				<div class="table-responsive">
					<table
						class="table text-start align-middle table-bordered table-hover mb-0">
						<thead style="text-align: center;">
							<tr>
								<th>Họ tên</th>
								<th>Ngày sinh</th>
								<th>Giới tính</th>
								<th>Địa chỉ</th>
								<th>Số điện thoại</th>
								<th>Email</th>
								<th>Tùy chọn</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach items="${NhanVien}" var="list2">
								<tr>
									<td>${list2.hoTenNV}</td>
									<td style="text-align: center;">${list2.ngaySinh}</td>
									<td style="text-align: center;">${list2.gioiTinh}</td>
									<td style="text-align: center;">${list2.diaChi}</td>
									<td style="text-align: center;">${list2.soDT}</td>
									<td>${list2.email}</td>
									<td style="text-align: center;"><a href="#"
										style="color: red;" title="Xóa"> <i
											class="fas fa-trash-alt"></i>
									</a></td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</div>
				<br>
				<div>
					<a href="DanhSachNVnoPBServlet?MaCV=2"
						class="btn btn-primary btn-round ms-auto" data-bs-toggle="modal"
						data-bs-target="#modalThemNhanVien"> <i class="fa fa-plus"></i>
						Thêm nhân viên
					</a>
				</div>
			</div>
		</div>
		<%@include file="Footer.jsp"%>
	</div>
	<!-- Modal -->
	<div class="modal fade" id="modalThemNhanVien" tabindex="-1"
		aria-labelledby="modalThemNhanVienLabel" aria-hidden="true">
		<div class="modal-dialog modal-lg">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="modalThemNhanVienLabel">Danh sách
						nhân viên chưa thuộc phòng ban</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<div class="table-responsive">
						<table class="table table-bordered">
							<thead>
								<tr>
									<th>STT</th>
									<th>Họ tên</th>
									<th>Ngày sinh</th>
									<th>Giới tính</th>
									<th>Địa chỉ</th>
									<th>Chọn</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${sessionScope.NhanVienNoPB}" var="nv" varStatus="status">
									<tr>
										<td style="text-align: center;">${status.index + 1}</td>
										<td>${nv.hoTenNV}</td>
										<td>${nv.ngaySinh}</td>
										<td>${nv.gioiTinh}</td>
										<td>${nv.diaChi}</td>
										<td><a href="ThemNVPBSevlet?MaNV=${nv.maNV},MaPB=${maPB}"
											class="btn btn-primary">Thêm</a></td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">Đóng</button>
				</div>
			</div>
		</div>
	</div>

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

	<script src="js/main.js"></script>
</body>
</html>


