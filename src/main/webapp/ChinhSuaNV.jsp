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
	function doUpdate(event) {
		if (!confirm("Bạn có muốn lưu những thay đổi không? Dữ liệu cũ sẽ bị mất!!!")) {
			event.preventDefault();
		}
	}
</script>

</head>
<body>
	<%@include file="Header.jsp"%>
	<div class="content">
		<%@include file="Menu.jsp"%>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light text-center rounded p-4">
				<div class="d-flex align-items-center justify-content-between mb-4">
					<h3 class="mb-0">Chỉnh sửa nhân viên</h3>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="row g-4">
				<div class="bg-light rounded h-100 p-4">
					<h6 class="mb-4">Thông tin nhân viên</h6>
					<c:set value="${DanhSachNV}" var="nv"></c:set>
					<form action="SuaNVServlet" method="POST">
						<div class="row mb-3">
							<input type="hidden" class="form-control" name="id"
								value="${nv.maNV}">
							<div class="col-sm-6">
								<label for="hoTenNV" class="col-form-label">Họ và tên</label> <input
									type="text" class="form-control" name="hoTenNV"
									value="${nv.hoTenNV}">
							</div>
							<div class="col-sm-6">
								<fieldset>
									<legend class="col-form-label pt-0">Giới tính</legend>
									<div class="d-flex justify-content-start">
										<div class="form-check me-3">
											<input class="form-check-input" type="radio" name="gioiTinh"
												value="Nam" ${nv.gioiTinh == 'Nam' ? 'checked' : ''}>
											<label class="form-check-label" for="nam">Nam</label>
										</div>
										<div class="form-check">
											<input class="form-check-input" type="radio" name="gioiTinh"
												value="Nữ" ${nv.gioiTinh == 'Nữ' ? 'checked' : ''}>
											<label class="form-check-label" for="nu">Nữ</label>
										</div>
									</div>
								</fieldset>
							</div>
						</div>

						<div class="row mb-3">
							<div class="col-sm-6">
								<label for="ngaySinh" class="col-form-label">Ngày sinh</label> <input
									type="date" class="form-control" name="ngaySinh"
									value="${nv.ngaySinh}">
							</div>
							<div class="col-sm-6">
								<label for="diaChi" class="col-form-label">Địa chỉ</label> <input
									type="text" class="form-control" name="diaChi"
									value="${nv.diaChi}">
							</div>
						</div>

						<div class="row mb-3">
							<div class="col-sm-6">
								<label for="soDT" class="col-form-label">Số điện thoại</label> <input
									type="number" class="form-control" name="soDT"
									value="${nv.soDT}">
							</div>
							<div class="col-sm-6">
								<label for="email" class="col-form-label">Email</label> <input
									type="email" class="form-control" name="email"
									value="${nv.email}">
							</div>
						</div>

						<div class="row mb-3">
							<div class="col-sm-6">
								<label for="phongBan" class="col-form-label">Phòng ban</label> <select
									class="form-control" name="phongBan">
									<c:forEach items="${Data}" var="list">
										<option value="${list.maPB}"
											${list.maPB == nv.maPB ? 'selected' : ''}>
											${list.tenPB}</option>
									</c:forEach>
								</select>
							</div>
							<div class="col-sm-6">
								<label for="chucVu" class="col-form-label">Chức vụ</label> <select
									class="form-control" name="chucVu">
									<option value="1" ${nv.maCV == 1 ? 'selected' : ''}>Tổ
										trưởng</option>
									<option value="2" ${nv.maCV == 2 ? 'selected' : ''}>Nhân
										viên</option>
									<option value="4" ${nv.maCV == 4 ? 'selected' : ''}>Quản
										lý</option>
								</select>
							</div>
						</div>

						<button type="submit" class="btn btn-primary"
							onclick="doUpdate(event)">Cập nhật</button>
					</form>

				</div>
			</div>
		</div>
		<%@include file="Footer.jsp"%>
	</div>
	<%@include file="script.jsp"%>
</body>
</html>


