<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="utf-8">
<title>Điểm danh bằng Camera</title>
<%@ include file="link.jsp" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
<script src="${pageContext.request.contextPath}/js/main.js"></script>
<style>
.attendance-wrap { max-width: 980px; margin: 30px auto; }
.card { background:#fff; border-radius:12px; box-shadow:0 2px 8px rgba(0,0,0,0.08); padding:20px;}
.video-box { width:100%; max-width:640px; margin:0 auto; background:#000; border-radius:8px; overflow:hidden; }
video { width:100%; height:auto; display:block; }
.controls { display:flex; gap:12px; justify-content:center; margin-top:12px; flex-wrap:wrap; }
.status { text-align:center; margin-top:14px; font-weight:600; }
.log { font-size:0.95rem; color:#444; margin-top:8px; text-align:center; }
.small { font-size:0.9rem; color:#666; }
.result-success { color: #1e7e34; }
.result-fail { color: #b02a37; }
.snapshot { display:block; margin:14px auto; max-width:320px; border-radius:8px; box-shadow:0 1px 6px rgba(0,0,0,0.06); }
</style>
</head>
<body>
<%@ include file="Header.jsp" %>
<div class="content">
    <%@ include file="MenuNV.jsp" %>
    <div class="attendance-wrap">
        <div class="card">
            <h3 style="text-align:center; margin-bottom:10px;">Điểm danh - Camera</h3>
            <p class="small" style="text-align:center; margin-bottom:18px;">
                Vui lòng cho phép truy cập camera. Giao diện này chụp ảnh từ webcam và gửi lên server để so khớp khuôn mặt.
            </p>
            <div class="video-box" id="videoBox">
                <video id="video" autoplay playsinline></video>
            </div>
            <div class="controls">
                <button id="startBtn" class="btn btn-primary">Bật camera</button>
                <button id="stopBtn" class="btn btn-secondary" disabled>Tắt camera</button>
                <button id="captureBtn" class="btn btn-success" disabled>Chụp & Điểm danh</button>
            </div>
            <div class="status" id="status">Trạng thái: <span id="statusText">Chưa kết nối</span></div>
            <div class="log" id="log"></div>
            <img id="snapshotImg" class="snapshot" src="#" alt="snapshot" style="display:none;">
            <div style="text-align:center; margin-top:14px;">
                <a href="NhanVien.jsp" class="btn btn-outline-primary">← Quay lại</a>
            </div>
        </div>
    </div>
<%@ include file="Footer.jsp" %>
</div>

<script>
(function(){
    const startBtn = document.getElementById('startBtn');
    const stopBtn = document.getElementById('stopBtn');
    const captureBtn = document.getElementById('captureBtn');
    const video = document.getElementById('video');
    const statusText = document.getElementById('statusText');
    const log = document.getElementById('log');
    const snapshotImg = document.getElementById('snapshotImg');
    const autoCaptureCheckbox = document.getElementById('autoCapture');
    const autoIntervalInput = document.getElementById('autoInterval');
    let stream = null;
    let autoTimer = null;

    function logMsg(txt) { log.textContent = txt; }

    async function startCamera() {
        try {
            stream = await navigator.mediaDevices.getUserMedia({ video: { width:1280, height:720 }, audio:false });
            video.srcObject = stream;
            video.onloadedmetadata = () => { captureBtn.disabled = false; };
            startBtn.disabled = true;
            stopBtn.disabled = false;
            statusText.textContent = 'Camera bật';
            statusText.className = '';
            logMsg('Camera đã kết nối. Bạn có thể chụp để điểm danh.');
        } catch (err) {
            console.error(err);
            statusText.textContent = 'Lỗi khi mở camera';
            statusText.className = 'result-fail';
            logMsg('Lỗi: ' + (err.message || err));
        }
    }

    function stopCamera() {
        if (stream) { stream.getTracks().forEach(t => t.stop()); video.srcObject = null; stream = null; }
        startBtn.disabled = false;
        stopBtn.disabled = true;
        captureBtn.disabled = true;
        statusText.textContent = 'Camera tắt';
        logMsg('Camera đã tắt.');
        clearAuto();
    }

    function clearAuto() { if(autoTimer){clearInterval(autoTimer); autoTimer=null;} autoCaptureCheckbox.checked=false; }

    function dataURLtoBlob(dataurl){
        const arr = dataurl.split(','), mime=arr[0].match(/:(.*?);/)[1];
        const bstr = atob(arr[1]); let n=bstr.length;
        const u8arr = new Uint8Array(n);
        while(n--){u8arr[n]=bstr.charCodeAt(n);}
        return new Blob([u8arr], {type:mime});
    }

    async function captureAndSend(){
        if(!stream){logMsg('Camera chưa bật.'); return;}
        if(video.videoWidth===0 || video.videoHeight===0){logMsg('Video chưa sẵn sàng.'); return;}
        const canvas = document.createElement('canvas');
        canvas.width = video.videoWidth;
        canvas.height = video.videoHeight;
        canvas.getContext('2d').drawImage(video,0,0,canvas.width,canvas.height);
        const dataUrl = canvas.toDataURL('image/jpeg',0.85);
        snapshotImg.src = dataUrl; snapshotImg.style.display = 'block';
        statusText.textContent = 'Đang gửi ảnh lên server...';
        logMsg('Đang gửi ảnh để nhận diện...');
        const blob = dataURLtoBlob(dataUrl);
        const form = new FormData();
        form.append('image', blob, 'capture.jpg');

        try{
            const resp = await fetch('${pageContext.request.contextPath}/RecognizeServlet',{
                method:'POST',
                body: form,
                credentials:'same-origin'
            });
            const data = await resp.json();
            if(!data || !data.results) throw new Error('Không có phản hồi hợp lệ');
            const result = data.results[0];

            if(result.match){
                const MaNV = result.MaNV;
                const params = new URLSearchParams();
                params.append('MaNV', MaNV);
                const res2 = await fetch('${pageContext.request.contextPath}/DiemDanhServlet', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
                    body: params.toString()
                });
                const resData = await res2.json();
                if(resData.status === 'success'){
                    statusText.textContent = 'Điểm danh thành công: ' + resData.username;
                    statusText.className = 'result-success';
                } else {
                    statusText.textContent = resData.message;
                    statusText.className = 'result-fail';
                }
                logMsg('Đã gửi thành công');

            } else {
                statusText.textContent = 'Không khớp khuôn mặt';
                statusText.className = 'result-fail';
                logMsg(result.reason || 'Không có đối tượng trong DB hoặc ảnh mờ');
            }

        }catch(err){
            console.error(err);
            statusText.textContent = 'Không tìm thấy khuôn mặt';
            statusText.className = 'result-fail';
            logMsg('Lỗi: vui lòng kiểm tra lại chất lượng ảnh và đảm bảo khuôn mặt nằm trong khung hình');
        }
    }

    startBtn.addEventListener('click', startCamera);
    stopBtn.addEventListener('click', stopCamera);
    captureBtn.addEventListener('click', captureAndSend);

    autoCaptureCheckbox.addEventListener('change', function(){
        if(this.checked){
            const sec=Math.max(3,parseInt(autoIntervalInput.value)||7);
            if(!stream){logMsg('Bật camera trước khi bật tự động.'); this.checked=false; return;}
            autoTimer=setInterval(captureAndSend, sec*1000);
            logMsg('Tự động chụp mỗi '+sec+' giây.');
        } else {
            clearAuto(); logMsg('Đã tắt chế độ tự động.');
        }
    });

    window.addEventListener('beforeunload', stopCamera);
})();
</script>
</body>
</html>
