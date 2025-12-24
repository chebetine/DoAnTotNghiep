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
<meta charset="UTF-8">
<title>Tính lương</title>
<%@include file="link.jsp"%>
</head>
<body>
	<%@include file="Header.jsp"%>
	<div class="content">
		<%@include file="Menu.jsp"%>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light text-center rounded p-4">
				<div>
					<h4 style='text-align: center'>Quản lý đơn giá</h4>
				</div>
			</div>
		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light rounded p-4">
				<div class="table-responsive">
					<form action="DonGiaServlet" method="post">
						<table class="table text-start align-middle table-hover mb-0">
							<thead style="text-align: center;">
								<tr>
									<th>STT</th>
									<th>Chức vụ</th>
									<th>Lương một buổi</th>
									<th>Lương tăng ca</th>
									<th>Phạt đi muộn</th>
									<th>Chỉnh sửa</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach items="${sessionScope.DonGia}" var="item"
									varStatus="status">
									<tr>
										<td style="text-align: center;">${status.index + 1}</td>
										<td style="text-align: center;">${item.danhSachCV.tenCV}</td>
										<td style="text-align: center;">${item.luongCoBan.luongMotBuoi}</td>
										<td style="text-align: center;">${item.luongCoBan.luongTangCaMotNgay}</td>
										<td style="text-align: center;">20000</td>
										<td style="text-align: center;">
											<button type="button" class="btn btn-sm btn-secondary"
												onclick="openEdit(${item.luongCoBan.maLCB},
                          '${item.luongCoBan.luongMotBuoi}',
                          '${item.luongCoBan.luongTangCaMotNgay}',
                          '20000')">
												⚙</button>
										</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
						<br>
					</form>
				</div>
			</div>

		</div>
		<div class="container-fluid pt-4 px-4">
			<div class="bg-light rounded p-4">
				<h5 >Lịch sử thay đổi: </h5>
				<div class="table-responsive">
					<table class="table text-start align-middle table-hover mb-0">
							<thead style="text-align: center;">
								<tr>
									<th>Ngày sửa</th>
									<th>Thời gian</th>
									<th>Loại đơn giá</th>
									<th>Đơn giá cũ</th>
									<th>Đơn giá mới</th>
									<th>Người sửa</th>
								</tr>
							</thead>
							<tbody>
									<tr>
										<td style="text-align: center;">2025-10-01</td>
										<td style="text-align: center;">13:40:00</td>
										<td style="text-align: center;">Lương một buổi</td>
										<td style="text-align: center;">3500000</td>
										<td style="text-align: center;">4500000</td>
										<td style="text-align: center;">Lê Công Thành</td>
									</tr>
							</tbody>
						</table>
				</div>
			</div>

		</div>
		<div id="editBox"
			style="display: none; position: fixed; top: 50%; left: 50%; transform: translate(-50%, -50%); background: #fff; padding: 20px; border: 1px solid #ccc; border-radius: 6px; z-index: 9999;">

			<h6>Chỉnh sửa đơn giá</h6>

			<input type="hidden" id="maLCB"> <label>Lương 1 buổi</label> <input
				type="number" id="oldBuoi" class="form-control mb-2" disabled>
			<input type="number" id="newBuoi" class="form-control mb-2">

			<label>Lương tăng ca</label> <input type="number" id="oldTC"
				class="form-control mb-2" disabled> <input type="number"
				id="newTC" class="form-control mb-2"> <label>Phạt đi
				muộn</label> <input type="number" id="oldMuon" class="form-control mb-2"
				disabled> <input type="number" id="newMuon"
				class="form-control mb-2">

			<div class="text-end mt-2">
				<button class="btn btn-secondary btn-sm" onclick="closeEdit()">Hủy</button>
				<button class="btn btn-primary btn-sm" onclick="saveEdit()">Lưu</button>
			</div>
		</div>

		<%@include file="Footer.jsp"%>
	</div>
	<%@include file="script.jsp"%>
	<script>
	function openEdit(maLCB, buoi, tc, muon) {
	    document.getElementById("maLCB").value = maLCB;

	    document.getElementById("oldBuoi").value = buoi;
	    document.getElementById("oldTC").value = tc;
	    document.getElementById("oldMuon").value = muon;

	    document.getElementById("newBuoi").value = buoi;
	    document.getElementById("newTC").value = tc;
	    document.getElementById("newMuon").value = muon;

	    document.getElementById("editBox").style.display = "block";
	}

	function closeEdit() {
	    document.getElementById("editBox").style.display = "none";
	}

	function saveEdit() {
	    if (!confirm("Thay đổi sẽ được lưu. Bạn có chắc không?")) return;

	    const maLCB = document.getElementById("maLCB").value;
	    const newBuoi = document.getElementById("newBuoi").value;
	    const newTC = document.getElementById("newTC").value;
	    const newMuon = document.getElementById("newMuon").value;

	    fetch("DonGiaServlet", {
	        method: "POST",
	        headers: { "Content-Type": "application/x-www-form-urlencoded" },
	        body:
	            "maLCB=" + maLCB +
	            "&luongMotBuoi=" + newBuoi +
	            "&luongTangCa=" + newTC +
	            "&phatDiMuon=" + newMuon
	    }).then(() => {
	        alert("Cập nhật thành công");
	        location.reload();
	    });
	}

</script>

</body>
</html>