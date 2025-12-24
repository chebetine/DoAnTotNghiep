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
	function doUpdate(event){
		if(!confirm("Bạn có muốn lưu những thay đổi không? Dữ liệu cũ sẽ bị mất!!!")){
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
					<h3 class="mb-0">Chỉnh sửa lương</h3>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="row g-4">
				<div class="bg-light rounded h-100 p-4">
					<h6 class="mb-4">Trang chỉnh sửa lương nhân viên</h6>
				</div>
			</div>
		</div>
		<%@include file="Footer.jsp"%>
	</div>
	<%@include file="script.jsp"%>
</body>
</html>


