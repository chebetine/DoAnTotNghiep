<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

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
    
    
<script>
    document.addEventListener("DOMContentLoaded", function () {
        const soQuanLy = ${sessionScope.QL};
        const soNhanVien = ${sessionScope.NV};

        const ctx = document.getElementById('chucvu').getContext('2d');
        const myChart = new Chart(ctx, {
            type: 'pie',
            data: {
                labels: ['Quản lý', 'Nhân viên'],
                datasets: [{
                    data: [soQuanLy, soNhanVien],
                    backgroundColor: ['rgba(75, 192, 192, 0.2)', 'rgba(255, 99, 132, 0.2)'],
                    borderColor: ['rgba(75, 192, 192, 1)', 'rgba(255, 99, 132, 1)'],
                    borderWidth: 1
                }]
            },
            options: {
                responsive: false,
                maintainAspectRatio: true,
                plugins: {
                    legend: {
                        display: true,
                        position: 'bottom'
                    }
                }
            }
        });

    });
</script>
<script>
    document.addEventListener("DOMContentLoaded", function () {
        const soNam = ${sessionScope.Nam};
        const soNu = ${sessionScope.Nu};

        const ctx = document.getElementById('gioitinh').getContext('2d');
        const myChart = new Chart(ctx, {
            type: 'pie',
            data: {
                labels: ['Nam', 'Nữ'],
                datasets: [{
                    data: [soNam, soNu],
                    backgroundColor: ['rgba(75, 192, 192, 0.2)', 'rgba(255, 99, 132, 0.2)'],
                    borderColor: ['rgba(75, 192, 192, 1)', 'rgba(255, 99, 132, 1)'],
                    borderWidth: 1
                }]
            },
            options: {
                responsive: false,
                maintainAspectRatio: true,
                plugins: {
                    legend: {
                        display: true,
                        position: 'bottom'
                    }
                }
            }
        });

    });
</script>
<script>
document.addEventListener("DOMContentLoaded", function () {
    const u18 = ${sessionScope.U18};
    const u25 = ${sessionScope.U25};
    const u35 = ${sessionScope.U35};
    const u50 = ${sessionScope.U50};
    const tren50 = ${sessionScope.Tren50};

    const ctx = document.getElementById('dotuoi').getContext('2d');
    const myChart = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: ['Dưới 18', 'Từ 18 đến 25', 'Từ 26 đến 35', 'Từ 36 đến 50', 'Trên 50'],
            datasets: [{
                label: 'Số lượng',
                data: [u18, u25, u35, u50, tren50],
                backgroundColor: [
                    'rgba(54, 162, 235, 0.2)',  
                    'rgba(255, 159, 64, 0.2)', 
                    'rgba(75, 192, 192, 0.2)',  
                    'rgba(153, 102, 255, 0.2)', 
                    'rgba(255, 99, 132, 0.2)'   
                ],
                borderColor: [
                    'rgba(54, 162, 235, 1)',  
                    'rgba(255, 159, 64, 1)',   
                    'rgba(75, 192, 192, 1)',  
                    'rgba(153, 102, 255, 1)',
                    'rgba(255, 99, 132, 1)'
                ],
                borderWidth: 1
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false, 
            scales: {
                y: {
                    beginAtZero: true 
                }
            },
            plugins: {
                legend: {
                    display: true,
                    position: 'bottom'
                }
            }
        }
    });
});

</script>

<script>
document.addEventListener("DOMContentLoaded", function () {
    const h20 = ${sessionScope.h20};
    const h40 = ${sessionScope.h40};
    const h60 = ${sessionScope.h60};
    const h80 = ${sessionScope.h80};
    const trenh80 = ${sessionScope.trenh80};

    const ctx = document.getElementById('lamthem').getContext('2d');
    const myChart = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: ['Dưới 20h', 'Từ 20h đến 40h', 'Từ 40h đến 60h', 'Từ 60h đến 80h', 'Trên 80h'],
            datasets: [{
                label: 'Số lượng',
                data: [h20, h40, h60, h80, trenh80],
                backgroundColor: [
                    'rgba(54, 162, 235, 0.2)',  
                    'rgba(255, 159, 64, 0.2)', 
                    'rgba(75, 192, 192, 0.2)',  
                    'rgba(153, 102, 255, 0.2)', 
                    'rgba(255, 99, 132, 0.2)'   
                ],
                borderColor: [
                    'rgba(54, 162, 235, 1)',  
                    'rgba(255, 159, 64, 1)',   
                    'rgba(75, 192, 192, 1)',  
                    'rgba(153, 102, 255, 1)',
                    'rgba(255, 99, 132, 1)'
                ],
                borderWidth: 1
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            scales: {
                y: {
                    beginAtZero: true
                }
            },
            plugins: {
                legend: {
                    display: true,
                    position: 'bottom'
                }
            }
        }
    });
});

</script>

<script> document.addEventListener("DOMContentLoaded", function () { 
	const dataPoints = [${sessionScope.luongtb.t1}, ${sessionScope.luongtb.t2}, ${sessionScope.luongtb.t3}, ${sessionScope.luongtb.t4}, ${sessionScope.luongtb.t5}, ${sessionScope.luongtb.t6}, ${sessionScope.luongtb.t7}, ${sessionScope.luongtb.t8}, ${sessionScope.luongtb.t9}, ${sessionScope.luongtb.t10}, ${sessionScope.luongtb.t11}, ${sessionScope.luongtb.t12}]; 
	const ctx = document.getElementById('luong').getContext('2d'); 
	const myChart = new Chart(ctx, { 
		type: 'line', data: { 
			labels: ['Tháng 1', 'Tháng 2', 'Tháng 3', 'Tháng 4', 'Tháng 5', 'Tháng 6', 'Tháng 7', 'Tháng 8', 'Tháng 9', 'Tháng 10', 'Tháng 11', 'Tháng 12'], 
			datasets: [{ label: 'Mức lương trung bình', 
				data: dataPoints, 
				backgroundColor: 'rgba(54, 162, 235, 0.2)', 
				borderColor: 'rgba(54, 162, 235, 1)', 
				borderWidth: 2, 
				fill: true, pointBackgroundColor: 'rgba(54, 162, 235, 1)', 
				pointRadius: 4, pointHoverBackgroundColor: 'rgba(75, 192, 192, 1)', 
				tension: 0.4 }] }, options: { 
					responsive: true, maintainAspectRatio: false, scales: { y: { beginAtZero: false } }, 
					plugins: { legend: { display: true, position: 'bottom' } } } }); }); 
</script>
<script>
document.addEventListener("DOMContentLoaded", function () {
    const xs = ${sessionScope.tkxl.xuatSac};
    const tot = ${sessionScope.tkxl.tot};
    const kha = ${sessionScope.tkxl.kha};
    const tb = ${sessionScope.tkxl.trungBinh};
    const yeu = ${sessionScope.tkxl.yeu};
    const cb = ${sessionScope.tkxl.canhBao};

    const data = [xs, tot, kha, tb, yeu, cb];

    const ctx = document.getElementById('xeploai').getContext('2d');
    const myChart = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: ['Xuất sắc', 'Tốt', 'Khá', 'Trung bình', 'Yếu', 'Cảnh báo'],
            datasets: [{
                label: 'Số lượng nhân viên theo xếp loại',
                data: data,
                backgroundColor: [
                    'rgba(54, 162, 235, 0.6)',
                    'rgba(75, 192, 192, 0.6)',
                    'rgba(255, 206, 86, 0.6)',
                    'rgba(153, 102, 255, 0.6)',
                    'rgba(255, 99, 132, 0.6)',
                    'rgba(201, 203, 207, 0.6)'
                ],
                borderColor: [
                    'rgba(54, 162, 235, 1)',
                    'rgba(75, 192, 192, 1)',
                    'rgba(255, 206, 86, 1)',
                    'rgba(153, 102, 255, 1)',
                    'rgba(255, 99, 132, 1)',
                    'rgba(201, 203, 207, 1)'
                ],
                borderWidth: 1
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            indexAxis: 'y',
            scales: {
                x: {
                    beginAtZero: true
                },
                y: {
                    ticks: {
                        autoSkip: false
                    }
                }
            },
            plugins: {
                legend: {
                    display: true,
                    position: 'bottom'
                }
            }
        }
    });
});
</script>


