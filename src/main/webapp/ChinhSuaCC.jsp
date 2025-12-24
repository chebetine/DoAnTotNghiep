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
</head>
<body>
	<%@include file="Header.jsp"%>
	<div class="content">
		<%@include file="Menu.jsp"%>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light text-center rounded p-4">
				<div class="d-flex align-items-center justify-content-between mb-4">
					<h3 class="mb-0">Chỉnh sửa chấm công</h3>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="row g-4">
				<div class="bg-light rounded h-100 p-4">
					
					<c:set value="${NVCC}" var="cc"></c:set>
					<h6 class="mb-4">Thông tin chấm công của ${cc.nhanVienPB.nhanVien.hoTenNV}</h6>
					<form action="SuaCCServlet" method="POST">
						<div class="row mb-3">
						<input type="hidden" class="form-control" name="id" value="${cc.chamCong.maCC}">
						<input type="hidden" class="form-control" name="maPB" value="${sessionScope.mapbcc}">
						<input type="hidden" class="form-control" name="thang" value="${sessionScope.thangcc}">
						<input type="hidden" class="form-control" name="nam" value="${sessionScope.namcc}">
							<div class="col-sm-6">
								<label for="ngaySinh" class="col-form-label">Số ngày làm</label> <input
									type="text" class="form-control" name="ngayFull"
									value="${cc.chamCong.soNgayFull}">
							</div>
							<div class="col-sm-6">
								<label for="ngaySinh" class="col-form-label">Số buổi làm</label> <input
									type="text" class="form-control" name="nuaNgay"
									value="${cc.chamCong.nuaNgay}">
							</div>
						</div>
						<div class="row mb-3">
							<div class="col-sm-6">
								<label for="diaChi" class="col-form-label">Số ngày nghỉ</label> <input
									type="text" class="form-control" name="ngayNghi"
									value="${cc.chamCong.ngayNghi}">
							</div>
							<div class="col-sm-6">
								<label for="soDT" class="col-form-label">Giờ làm thêm</label> <input
									type="number" class="form-control" name="lamThem"
									value="${cc.chamCong.gioLamThem}">
							</div>
						</div>

						<div class="row mb-3">
							
						</div>

						<button type="submit" class="btn btn-primary">Cập nhật</button>
					</form>

				</div>
			</div>
		</div>
		<%@include file="Footer.jsp"%>
	</div>
	<%@include file="script.jsp"%>
</body>
</html>


