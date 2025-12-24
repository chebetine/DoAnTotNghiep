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
<title>Thêm nhân viên</title>
<meta content="width=device-width, initial-scale=1.0" name="viewport">
<meta content="" name="keywords">
<meta content="" name="description">

<%@include file="link.jsp"%>
</head>
<body>
	<%@include file="Header.jsp"%>
	<div class="content">
		<%@include file="Menu.jsp"%>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light text-center rounded p-4">
				<div class="d-flex align-items-center justify-content-between mb-4">
					<h3 class="mb-0">Thêm mới phòng ban</h3>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="row g-4">
				<div class="bg-light rounded h-100 p-4">
					<h6 class="mb-4">Thông tin phòng ban</h6>
					<form action="ThemPBServlet" method="POST">
						<div class="row mb-3">
							<div class="col-sm-6">
								<label for="inputEmail3" class="col-form-label">Tên
									phòng ban</label> <input type="text" class="form-control" name="tenPB">
							</div>
							<div class="col-sm-6">
								<div class="col-sm-6">
									<label for="inputPassword3" class="col-form-label">Ngày
										tạo</label> <input type="date" class="form-control" name="ngayTao"
										id="ngayTao" readonly>
								</div>
							</div>
							<div class="row mb-3">
								<div class="col-sm-6">
									<label for="inputNguoiTao" class="col-form-label">Người
										tạo</label> <input type="text" class="form-control" id="nguoiTao"
										value="${sessionScope.account.hoTenNV}" readonly> <input
										type="hidden" name="nguoiTao"
										value="${sessionScope.account.maNV}">
								</div>
								<div class="col-sm-6">
									<label for="inputEmail3" class="col-form-label">Mô tả
										phòng ban</label> <input type="text" class="form-control" name="moTa">
								</div>
							</div>
							<button type="submit" class="btn btn-primary">Thêm mới</button>
						</div>
					</form>
				</div>
			</div>
		</div>
		<%@include file="Footer.jsp"%>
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

	<!-- Template Javascript -->
	<script>
		// Lấy ngày hiện tại
		const today = new Date();
		const formattedDate = today.toISOString().split('T')[0];

		// Gán giá trị mặc định cho input
		document.getElementById('ngayTao').value = formattedDate;
	</script>

	<script src="js/main.js"></script>

</body>
</html>


