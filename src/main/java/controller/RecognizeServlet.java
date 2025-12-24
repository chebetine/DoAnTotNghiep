package controller;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/RecognizeServlet")
@MultipartConfig
public class RecognizeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String FLASK_API="http://127.0.0.1:5000/recognize";

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out=response.getWriter();
        Part imagePart=request.getPart("image");

        if(imagePart==null || imagePart.getSize()==0){
            out.write("{\"match\":false,\"message\":\"Không có ảnh gửi lên server.\"}");
            return;
        }

        try{
            byte[] imgBytes=imagePart.getInputStream().readAllBytes();
            String boundary="----JavaFormBoundary"+System.currentTimeMillis();
            URL url=new URL(FLASK_API);
            HttpURLConnection conn=(HttpURLConnection)url.openConnection();
            conn.setDoOutput(true);
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type","multipart/form-data; boundary="+boundary);

            try(DataOutputStream dos=new DataOutputStream(conn.getOutputStream())){
                dos.writeBytes("--"+boundary+"\r\n");
                dos.writeBytes("Content-Disposition: form-data; name=\"image\"; filename=\"capture.jpg\"\r\n");
                dos.writeBytes("Content-Type: image/jpeg\r\n\r\n");
                dos.write(imgBytes);
                dos.writeBytes("\r\n--"+boundary+"--\r\n");
                dos.flush();
            }

            InputStream is=(conn.getResponseCode()==200)?conn.getInputStream():conn.getErrorStream();
            String jsonResponse=new String(is.readAllBytes(),"UTF-8");
            conn.disconnect();
            out.write(jsonResponse);

        }catch(Exception e){
            e.printStackTrace();
            out.write("{\"match\":false,\"message\":\"Lỗi kết nối Flask: "+e.getMessage().replace("\"","'")+"\"}");
        }finally{
            out.flush();
            out.close();
        }
    }
}
