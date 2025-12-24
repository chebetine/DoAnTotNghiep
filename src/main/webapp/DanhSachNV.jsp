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
        let lydo = prompt("Vui lòng nhập lý do để xóa nhân viên " + hoten + ":");
        
        if (lydo) {
            if (confirm("Bạn có chắc chắn muốn xóa nhân viên " + hoten + 
                        " khỏi hệ thống không?\n\nLý do: " + lydo + 
                        "\n\nToàn bộ dữ liệu liên quan đến nhân viên sẽ bị xóa!!!")) {
                window.location = "XoaNVServlet?id=" + id + "&lydo=" + encodeURIComponent(lydo);
            }
        } else {
            alert("Bạn cần nhập lý do để thực hiện thao tác xóa.");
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
					<h3 class="mb-0">Danh sách nhân viên do bạn quản lý:</h3>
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
												<th>Phòng ban</th>
												<th>Chức vụ</th>
												<th>Tùy chọn</th>
											</tr>
										</thead>
										<tbody>
											<c:forEach items="${sessionScope.NhanVien}" var="item"
												varStatus="status">
												<tr >
													<td>${status.index + 1}</td>
													<td>${item.nhanVien.hoTenNV}</td>
													<td>${item.nhanVien.ngaySinh}</td>
													<td>${item.nhanVien.gioiTinh}</td>
													<td>${item.nhanVien.diaChi}</td>
													<td>${item.nhanVien.soDT}</td>
													<td>${item.nhanVien.email}</td>
													<td>${item.phongBan.tenPB}</td>
													<td>${item.chucVu.tenCV}</td>
													<td><a href="SuaNVServlet?id=${item.nhanVien.maNV}"
														style="color: green;"> <i class="fas fa-edit"></i>
													</a> &nbsp; <a href="#"
														onclick="doDelete('${item.nhanVien.maNV}', '${item.nhanVien.hoTenNV}')"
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