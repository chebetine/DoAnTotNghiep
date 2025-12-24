<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.sql.*"%>
<%@ page import="dal.KetNoi"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">

<head>
	<meta charset="utf-8">
	<meta content="width=device-width, initial-scale=1.0" name="viewport">
	<title>Hồ sơ cá nhân</title>
	<meta content="" name="description">
	<meta content="" name="keywords">
	<%@include file="link.jsp"%>
	<style>
		.info-card {
			background: #fff;
			border-radius: 12px;
			box-shadow: 0 2px 8px rgba(0,0,0,0.08);
			padding: 25px 35px;
			max-width: 900px;
			margin: 0 auto;
		}
		.info-row {
			display: flex;
			justify-content: space-between;
			border-bottom: 1px solid #eee;
			padding: 12px 0;
		}
		.info-label {
			font-weight: 600;
			color: #333;
			width: 30%;
		}
		.info-value {
			width: 65%;
			color: #555;
		}
		.page-title {
			text-align: center;
			font-size: 24px;
			font-weight: 700;
			color: #444;
			margin-bottom: 25px;
		}
	</style>
</head>

<body>
	<%@include file="Header.jsp"%>
	<div class="content">
		<%@include file="MenuNV.jsp"%>

		<div class="container-fluid pt-4 px-4">
			<div class="info-card">
				<h3 class="page-title">Hồ sơ cá nhân</h3>

				<c:set value="${DanhSachNV}" var="nv"></c:set>

				<div class="info-row">
					<div class="info-label">Họ và tên</div>
					<div class="info-value">${nv.hoTenNV}</div>
				</div>

				<div class="info-row">
					<div class="info-label">Giới tính</div>
					<div class="info-value">${nv.gioiTinh}</div>
				</div>

				<div class="info-row">
					<div class="info-label">Ngày sinh</div>
					<div class="info-value">${nv.ngaySinh}</div>
				</div>

				<div class="info-row">
					<div class="info-label">Địa chỉ</div>
					<div class="info-value">${nv.diaChi}</div>
				</div>

				<div class="info-row">
					<div class="info-label">Số điện thoại</div>
					<div class="info-value">${nv.soDT}</div>
				</div>

				<div class="info-row">
					<div class="info-label">Email</div>
					<div class="info-value">${nv.email}</div>
				</div>

				<div class="info-row">
					<div class="info-label">Phòng ban</div>
					<div class="info-value">
						<c:forEach items="${Data}" var="pb">
							<c:if test="${pb.maPB == nv.maPB}">${pb.tenPB}</c:if>
						</c:forEach>
					</div>
				</div>

				<div class="info-row">
					<div class="info-label">Chức vụ</div>
					<div class="info-value">${nv.maCV == 1 ? 'Quản lý' : 'Nhân viên'}</div>
				</div>

				<div class="text-center mt-4">
					<a href="NhanVien.jsp" class="btn btn-outline-primary px-4">← Quay lại</a>
				</div>
			</div>
		</div>

		<%@include file="Footer.jsp"%>
	</div>
	<%@include file="script.jsp"%>
</body>
</html>
