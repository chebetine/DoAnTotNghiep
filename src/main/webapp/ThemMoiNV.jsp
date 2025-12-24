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
    <title>Thêm mới nhân viên</title>
    <meta content="" name="description">
    <meta content="" name="keywords">
    <%@include file="link.jsp"%>
    <script>
        function validateForm() {
            let ngaysinh = document.getElementById("ngaysinh").value;
            let sodt = document.getElementById("sodt").value;

            let today = new Date();
            let birthDate = new Date(ngaysinh);
            let age = today.getFullYear() - birthDate.getFullYear();
            let monthDiff = today.getMonth() - birthDate.getMonth();
            if (monthDiff < 0 || (monthDiff === 0 && today.getDate() < birthDate.getDate())) {
                age--;
            }

            if (age < 18) {
                alert("Ngày sinh không hợp lệ! Nhân viên phải đủ 18 tuổi.");
                return false;
            }

            let phoneRegex = /^0\d{9}$/;
            if (!phoneRegex.test(sodt)) {
                alert("Số điện thoại không hợp lệ! Phải bắt đầu bằng số 0 và có đúng 10 chữ số.");
                return false;
            }

            return true;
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
                    <h3 class="mb-0">Thêm mới nhân viên của bạn</h3>
                </div>
                <br>
                <c:if test="${not empty sessionScope.ThongBao}">
					<div class="alert alert-warning">${sessionScope.ThongBao}</div>
				</c:if>
            </div>
        </div>
        <div class="container-fluid pt-4 px-4">
            <div class="row g-4">
                <div class="bg-light rounded h-100 p-4">
                    <h6 class="mb-4">Thông tin nhân viên</h6>
                    <form action="ThemMoiNVServlet" method="POST" onsubmit="return validateForm();">
                        <div class="row mb-3">
                            <div class="col-sm-6">
                                <label class="col-form-label">Họ và tên</label>
                                <input type="text" class="form-control" name="hoTenNV">
                            </div>
                            <div class="col-sm-6">
                                <fieldset>
                                    <legend class="col-form-label pt-0">Giới tính</legend>
                                    <div class="d-flex justify-content-start">
                                        <div class="form-check me-3">
                                            <input class="form-check-input" type="radio" name="gioiTinh"
                                                value="Nam" checked>
                                            <label class="form-check-label">Nam</label>
                                        </div>
                                        <div class="form-check">
                                            <input class="form-check-input" type="radio" name="gioiTinh" value="Nữ">
                                            <label class="form-check-label">Nữ</label>
                                        </div>
                                    </div>
                                </fieldset>
                            </div>
                        </div>
                        <div class="row mb-3">
                            <div class="col-sm-6">
                                <label class="col-form-label">Ngày Sinh</label>
                                <input type="date" class="form-control" name="ngaySinh" id="ngaysinh">
                            </div>
                            <div class="col-sm-6">
                                <label class="col-form-label">Địa chỉ</label>
                                <input type="text" class="form-control" name="diaChi">
                            </div>
                        </div>
                        <div class="row mb-3">
                            <div class="col-sm-6">
                                <label class="col-form-label">Số điện thoại</label>
                                <input type="number" class="form-control" name="soDT" id="sodt">
                            </div>
                            <div class="col-sm-6">
                                <label class="col-form-label">Email</label>
                                <input type="email" class="form-control" name="email">
                            </div>
                        </div>
                        <div class="row mb-3">
                            <div class="col-sm-6">
                                <label class="col-form-label">Phòng ban</label>
                                <select class="form-control" name="phongBan">
                                    <c:forEach items="${sessionScope.PhongBan}" var="item">
                                        <option value="${item.maPB}">${item.tenPB}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="col-sm-6">
                                <label class="col-form-label">Chức vụ</label>
                                <select class="form-control" name="chucVu">
                                    <option value="1">Tổ trưởng</option>
                                    <option value="2">Nhân viên</option>
                                    <option value="4">Quản lý</option>
                                </select>
                            </div>
                        </div>
                        <button type="submit" class="btn btn-primary">Thêm mới</button>
                    </form>
                </div>
                
            </div>
        </div>
        <%@include file="Footer.jsp"%>
    </div>
    <%@include file="script.jsp"%>
</body>

</html>
