package Controllers;

import DAO.ProductDAO;
import Models.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet; // Quan trọng
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;

// Dùng Annotation để đăng ký Servlet (Không cần web.xml nữa)
@WebServlet(name = "ChatServlet", urlPatterns = {"/ChatServlet"})
public class ChatServlet extends HttpServlet {

    // DÁN API KEY CỦA BẠN VÀO ĐÂY (Lưu ý: Bảo mật API key, không để lộ public)
    private static final String API_KEY = "AIzaSyDT-pxcufuiA5qpOOMIvlnRZZK8t3lKFek";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Cấu hình Tiếng Việt và JSON
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");

        // 2. Lấy câu hỏi từ người dùng
        String userMessage = request.getParameter("message");
        String reply = "";

        if (userMessage == null || userMessage.trim().isEmpty()) {
            reply = "Bạn cần giúp gì không ạ?";
        } else {
            String msgLower = userMessage.toLowerCase();

            // 3. ƯU TIÊN: Kiểm tra từ khóa cứng trước (Nhanh, Miễn phí)
            reply = checkKeywords(msgLower);

            // 4. NẾU KHÔNG CÓ TỪ KHÓA -> Gọi Google Gemini AI
            if (reply == null) {
                reply = callGeminiAI(userMessage);
            }
        }

        // 5. Trả về kết quả JSON cho file JSP
        try (PrintWriter out = response.getWriter()) {
            // Tạo chuỗi JSON thủ công: {"reply": "Nội dung trả lời"}
            String jsonResponse = "{\"reply\": \"" + escapeJson(reply) + "\"}";
            out.print(jsonResponse);
        }
    }

    // --- HÀM 1: KIỂM TRA TỪ KHÓA ---
    private String checkKeywords(String msg) {
        if (msg.contains("xin chào") || msg.contains("hi") || msg.contains("hello")) {
            return "Chào bạn! Mình là Reyna trợ lý TechHub. Reyna có thể giúp bạn tìm điện thoại, laptop hay phụ kiện ạ?";
        }
        if (msg.contains("bạn là ai") || msg.contains("tên gì")) {
            return "Mình là Reyna hỗ trợ khách hàng của TechHub. Reyna ở đây để giúp bạn mua sắm dễ dàng hơn!";
        }
        if (msg.contains("admin") || msg.contains("chủ shop") || msg.contains("liên hệ")) {
            return "Admin của shop là anh Thái (Zalo: 0979923347). Anh ấy rất nhiệt tình đấy ạ!";
        }
        if (msg.contains("địa chỉ") || msg.contains("ở đâu")) {
            return "Địa chỉ của TechHub là: 123 Đường vào tim Thái, Đảo trên trời 94. Mời bạn ghé xem ạ!";
        }
        if (msg.contains("bảo hành")) {
            return "Sản phẩm tại TechHub được bảo hành chính hãng 12 tháng. Lỗi 1 đổi 1 trong 30 ngày đầu nhé.";
        }
        return null; // Không khớp từ khóa nào
    }

    // --- HÀM 2: GỌI GOOGLE GEMINI API ---
    private String callGeminiAI(String userMessage) {

        String apiUrl = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + API_KEY;
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            // --- Thêm danh sách sản phẩm vào prompt ---

            StringBuilder productInfo = new StringBuilder();
            ProductDAO productDAO = new ProductDAO(); // Tạo DAO
            List<Product> productList = productDAO.getAllProducts(); // Lấy tất cả sản phẩm

            for (Product p : productList) {
                productInfo.append("- ")
                        .append(p.getName()) // Tên sản phẩm
                        .append(" (")
                        .append(p.getCategoryId()) // Loại sản phẩm
                        .append("): ")
                        .append(p.getDescription())// Mô tả
                        .append(" - Giá: ")
                        .append(p.getPrice()) // Giá
                        .append("\n");
            }
            String systemInstruction = "Bạn là Reyna là nhân viên tư vấn của TechHub. Hãy dựa trên danh sách sản phẩm sau để tư vấn khách hàng. Trả lời ngắn gọn, thân thiện, tập trung vào điện thoại/laptop/phụ kiện dưới 50 từ.\nDanh sách sản phẩm:\n"
                    + productInfo.toString()
                    + "Khách hỏi: " + userMessage;
            // Tạo JSON Body gửi đi
            String jsonInputString = "{\"contents\": [{\"parts\": [{\"text\": \"" + escapeJson(systemInstruction + userMessage) + "\"}]}]}";

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonInputString.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == 200) {
                // Đọc phản hồi từ Google
                try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                    StringBuilder response = new StringBuilder();
                    String responseLine;
                    while ((responseLine = br.readLine()) != null) {
                        response.append(responseLine.trim());
                    }
                    return extractTextFromGeminiResponse(response.toString());
                }
            } else {
                return "Xin lỗi, Reyna đang ngủ (Mã lỗi API: " + responseCode + "). Vui lòng thử lại sau.";
            }
        } catch (Exception e) {
            return "Xin lỗi, có lỗi khi kết nối với Reyna: " + e.getMessage();
        }
    }

    // --- HÀM 3: TRÍCH XUẤT TEXT TỪ RESPONSE GEMINI ---
    private String extractTextFromGeminiResponse(String jsonResponse) {
        // Giả sử response JSON có cấu trúc: {"candidates": [{"content": {"parts": [{"text": "nội dung"}]}}]}
        // Đây là parse đơn giản, bạn có thể dùng thư viện JSON như Gson nếu cần
        try {
            int start = jsonResponse.indexOf("\"text\": \"") + 9;
            int end = jsonResponse.indexOf("\"", start);
            if (start > 8 && end > start) {
                return jsonResponse.substring(start, end).replace("\\n", "\n").replace("\\\"", "\"");
            }
        } catch (Exception e) {
            // Nếu parse lỗi, trả về mặc định
        }
        return "Xin lỗi, không thể xử lý phản hồi từ Reyna.";
    }

    // --- HÀM 4: ESCAPE JSON ---
    private String escapeJson(String text) {
        return text.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r");
    }
}
