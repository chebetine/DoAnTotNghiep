<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<div class="sidebar pe-4 pb-3 bg-light">
    <nav class="navbar navbar-light">
        <div class="d-flex align-items-center ms-4 mb-4" style="margin-top:50px;">
            <div class="position-relative">
                <img class="rounded-circle" src="img/user.jpg" alt="User Avatar" style="width: 40px; height: 40px;">
                <div class="bg-success rounded-circle border border-2 border-white position-absolute end-0 bottom-0 p-1"></div>
            </div>
            <div class="ms-3">
                <h6 class="mb-0">${sessionScope.account.hoTenNV}</h6>
<span>Nhân viên</span>

            </div>
        </div>
        <div class="navbar-nav w-100">
          	<a href="HoSoNVServlet" class="nav-item nav-link">
    <i class="fa fa-user me-2"></i>Hồ sơ cá nhân
</a>

            <a href="DiemDanh.jsp" class="nav-item nav-link">
                <i class="fa fa-th me-2"></i>Chấm công
            </a>
            <a href="DuAnDPT.jsp" class="nav-item nav-link">
                <i class="fa fa-laptop me-2"></i>Thống kê
            </a>
            <a href="Login.jsp" class="nav-item nav-link">
                <i class="fa fa-door-open me-2"></i>Đăng xuất
            </a>
        </div>
    </nav>
</div>

</body>
</html>