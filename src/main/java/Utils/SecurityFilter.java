/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utils;

/**
 *
 * @author quoct
 */
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Filter này dùng để "bảo vệ" các trang admin và các trang của user.
 * Nó chạy trước tất cả các Servlet.
 */
public class SecurityFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false); // Lấy session (không tạo mới)

        // Lấy đường dẫn user đang cố truy cập (ví dụ: /TechHub/AdminProductServlet)
        String requestURI = httpRequest.getRequestURI();
        // Lấy contextPath (ví dụ: /TechHub)
        String contextPath = httpRequest.getContextPath();
        
        // Lấy đường dẫn tương đối (ví dụ: /AdminProductServlet)
        String path = requestURI.substring(contextPath.length());

        // Lấy thông tin đăng nhập từ session
        boolean isLoggedIn = (session != null && session.getAttribute("userId") != null);
        String userRole = (isLoggedIn) ? (String) session.getAttribute("userRole") : null;

        // === 1. BẢO VỆ TRANG ADMIN ===
        // Nếu đường dẫn bắt đầu bằng /Admin (ví dụ: /AdminProductServlet, /admin/order/detail.jsp)
        if (path.startsWith("/Admin") || path.startsWith("/admin/")) {
            
            if (!isLoggedIn) {
                // Lỗi 1: Chưa đăng nhập -> Đá về trang chủ
                httpResponse.sendRedirect(contextPath + "/ProductServlet");
                return;
            }
            
            if (userRole == null || !userRole.equals("admin")) {
                // Lỗi 2: Đã đăng nhập nhưng KHÔNG PHẢI admin -> Đá về trang chủ
                httpResponse.sendRedirect(contextPath + "/ProductServlet");
                return;
            }
            
            // Nếu là admin: Cho qua
            chain.doFilter(request, response);
            return;
        }

        // === 2. BẢO VỆ TRANG USER (Cần đăng nhập) ===
        // (Ví dụ: Giỏ hàng, Thanh toán, Xem đơn hàng, Hủy đơn)
        if (path.startsWith("/CartServlet") || 
            path.startsWith("/OrderServlet") ||
            path.startsWith("/user/checkout.jsp") ||
            path.startsWith("/user/orders.jsp") ||
            path.startsWith("/user/order-detail.jsp") ||
            path.startsWith("/user/edit-address.jsp")) {
            
            if (!isLoggedIn) {
                // Lỗi 3: Chưa đăng nhập -> Bắt đăng nhập
                httpResponse.sendRedirect(contextPath + "/auth/login.jsp");
                return;
            }
        }
        
        // === 3. TRANG CÔNG KHAI ===
        // (Trang chủ, trang đăng nhập, đăng ký, CSS, JS, ảnh...)
        // Nếu không phải 2 trường hợp trên, cho qua.
        chain.doFilter(request, response);
    }

    // Các phương thức init và destroy (không cần code ở giữa)
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Không cần khởi tạo gì
    }

    @Override
    public void destroy() {
        // Không cần hủy gì
    }
}