package Controllers;

import DAO.OrderDAO;
import Models.Order;
import Models.OrderDetail; // THÊM IMPORT
import Models.OrderCancel; // THÊM IMPORT
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class AdminOrderServlet extends HttpServlet {
    private OrderDAO orderDAO = new OrderDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8"); // Thêm
        response.setContentType("text/html;charset=UTF-8"); // Thêm
        
        String action = request.getParameter("action");
        if(action == null) action = "list";
        
        try { // Thêm try-catch
            switch(action){
                case "detail":
                    int orderId = Integer.parseInt(request.getParameter("id"));
                    Order order = orderDAO.getOrderById(orderId);
                    
                    // SỬA 1: Lấy chi tiết đơn hàng và lý do hủy
                    List<OrderDetail> details = orderDAO.getOrderDetailsByOrderId(orderId);
                    OrderCancel cancelReason = orderDAO.getOrderCancelReason(orderId);
                    
                    request.setAttribute("order", order);
                    request.setAttribute("orderDetails", details); // Gửi chi tiết
                    request.setAttribute("cancelReason", cancelReason); // Gửi lý do hủy
                    
                    request.getRequestDispatcher("/admin/order/detail.jsp").forward(request,response);
                    break;
                case "delete":
                    // (Lưu ý: Logic xóa có thể cần được xem lại, nhưng giữ nguyên theo code cũ)
                    orderId = Integer.parseInt(request.getParameter("id"));
                    orderDAO.deleteOrder(orderId);
                    response.sendRedirect("AdminOrderServlet");
                    break;
                default:
                    List<Order> list = orderDAO.getAllOrders();
                    request.setAttribute("orders", list);
                    request.getRequestDispatcher("/admin/order/list.jsp").forward(request,response);
                    break;
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
            response.sendRedirect("AdminOrderServlet");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8"); // Thêm UTF-8
        
        String action = request.getParameter("action");
        
        if(action != null && action.equals("updateStatus")){
            int orderId = Integer.parseInt(request.getParameter("orderId"));
            String status = request.getParameter("status");
            
            // SỬA 1: Lấy lý do hủy từ form
            String reason = request.getParameter("cancelReason");
            
            // Cập nhật trạng thái
            orderDAO.updateOrderStatus(orderId, status);
            
            // SỬA 2: Nếu admin Hủy hoặc Hoàn tiền, LƯU LÝ DO
            if ("Đã hủy".equals(status) || "Đã hoàn tiền".equals(status)) {
                // Chỉ lưu nếu lý do không rỗng
                if (reason != null && !reason.trim().isEmpty()) {
                    orderDAO.addOrderCancelReason(orderId, reason, "admin");
                }
            }
            
            // Tải lại trang chi tiết để thấy thay đổi
            response.sendRedirect("AdminOrderServlet?action=detail&id=" + orderId);
        }
    }
}