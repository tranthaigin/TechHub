package Controllers;

import DAO.CartDAO;
import DAO.OrderDAO;
import Models.Cart;
import Models.CartItem;
import Models.Order;
import Models.OrderDetail;
import Models.OrderCancel; // THÊM IMPORT
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class OrderServlet extends HttpServlet {
    private OrderDAO orderDAO = new OrderDAO();
    private CartDAO cartDAO = new CartDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8"); // Thêm
        response.setContentType("text/html;charset=UTF-8"); // Thêm
        
        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");
        if(userId == null){
            response.sendRedirect(request.getContextPath() + "/auth/login.jsp");
            return;
        }
        
        String action = request.getParameter("action");
        if(action==null) action="list";
        
        try {
            switch(action){
                case "checkout":
                    Cart cart = cartDAO.getCartByUserId(userId);
                    List<CartItem> cartItems;
                    if(cart != null) {
                        cartItems = cartDAO.getCartItems(cart.getId());
                    } else {
                        cartItems = new java.util.ArrayList<>();
                    }
                    if(cartItems.isEmpty()) {
                        response.sendRedirect("CartServlet");
                        return;
                    }
                    request.setAttribute("cartItems", cartItems);
                    request.getRequestDispatcher("/user/checkout.jsp").forward(request,response);
                    break;
                    
                // SỬA 1: THÊM ACTION XEM CHI TIẾT
                case "viewDetail":
                    int orderId = Integer.parseInt(request.getParameter("id"));
                    Order order = orderDAO.getOrderById(orderId);
                    
                    // Chỉ cho user xem đơn hàng của chính họ
                    if (order == null || order.getUserId() != userId) {
                        response.sendRedirect("OrderServlet");
                        return;
                    }
                    
                    List<OrderDetail> details = orderDAO.getOrderDetailsByOrderId(orderId);
                    OrderCancel cancelReason = orderDAO.getOrderCancelReason(orderId); // Lấy lý do hủy (nếu có)
                    
                    request.setAttribute("order", order);
                    request.setAttribute("orderDetails", details);
                    request.setAttribute("cancelReason", cancelReason); // Gửi lý do hủy
                    
                    request.getRequestDispatcher("/user/order-detail.jsp").forward(request, response);
                    break;

                // SỬA 2: THÊM ACTION SỬA ĐỊA CHỈ
                case "editAddress":
                    orderId = Integer.parseInt(request.getParameter("id"));
                    order = orderDAO.getOrderById(orderId);
                    if (order == null || order.getUserId() != userId) {
                        response.sendRedirect("OrderServlet");
                        return;
                    }
                    request.setAttribute("order", order);
                    request.getRequestDispatcher("/user/edit-address.jsp").forward(request, response);
                    break;
                    
                case "list":
                default:
                    List<Order> orders = orderDAO.getOrdersByUser(userId);
                    request.setAttribute("orders", orders);
                    request.getRequestDispatcher("/user/orders.jsp").forward(request,response);
                    break;
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
            response.sendRedirect("OrderServlet");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8"); // Thêm
        response.setContentType("text/html;charset=UTF-8"); // Thêm
        
        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");
        if(userId == null){
            response.sendRedirect(request.getContextPath() + "/auth/login.jsp");
            return;
        }
        
        String action = request.getParameter("action");
        if(action == null) {
            response.sendRedirect("ProductServlet");
            return;
        }
        
        switch(action) {
            case "processPayment":
                // (Giữ nguyên code "processPayment" từ lần trước)
                String paymentMethod = request.getParameter("paymentMethod");
                String receiverName = request.getParameter("receiverName");
                String receiverPhone = request.getParameter("receiverPhone");
                String shippingAddress = request.getParameter("shippingAddress");

                Cart cart = cartDAO.getCartByUserId(userId);
                List<CartItem> cartItems = cartDAO.getCartItems(cart.getId());
                double totalAmount = 0;
                for(CartItem item : cartItems) {
                    totalAmount += item.getProduct().getPrice() * item.getQuantity();
                }

                if("Chuyển khoản".equals(paymentMethod)) {
                    session.setAttribute("receiverName", receiverName);
                    session.setAttribute("receiverPhone", receiverPhone);
                    session.setAttribute("shippingAddress", shippingAddress);
                    session.setAttribute("paymentMethod", paymentMethod);
                    session.setAttribute("totalAmount", totalAmount);
                    response.sendRedirect(request.getContextPath() + "/user/bank-transfer.jsp");
                    
                } else if ("Tiền mặt".equals(paymentMethod)) {
                    String status = "Chờ xác nhận";
                    Order newOrder = createOrder(userId, receiverName, receiverPhone, shippingAddress, paymentMethod, status, totalAmount, cartItems);
                    List<OrderDetail> details = orderDAO.getOrderDetailsByOrderId(newOrder.getOrderId());
                    request.setAttribute("order", newOrder);
                    request.setAttribute("orderDetails", details);
                    request.getRequestDispatcher("/user/order-success.jsp").forward(request, response);
                }
                break;
                
            case "placeOrder":
                // (Giữ nguyên code "placeOrder" từ lần trước)
                String name = (String) session.getAttribute("receiverName");
                String phone = (String) session.getAttribute("receiverPhone");
                String address = (String) session.getAttribute("shippingAddress");
                String payMethod = (String) session.getAttribute("paymentMethod");
                Double total = (Double) session.getAttribute("totalAmount");
                
                Cart cartFromSession = cartDAO.getCartByUserId(userId);
                List<CartItem> itemsFromSession = cartDAO.getCartItems(cartFromSession.getId());
                String status = "Đã thanh toán (Chờ xác nhận)";
                
                Order newOrder = createOrder(userId, name, phone, address, payMethod, status, total, itemsFromSession);
                
                session.removeAttribute("receiverName");
                session.removeAttribute("receiverPhone");
                session.removeAttribute("shippingAddress");
                session.removeAttribute("paymentMethod");
                session.removeAttribute("totalAmount");

                List<OrderDetail> details = orderDAO.getOrderDetailsByOrderId(newOrder.getOrderId());
                request.setAttribute("order", newOrder);
                request.setAttribute("orderDetails", details);
                request.getRequestDispatcher("/user/order-success.jsp").forward(request, response);
                break;
                
            // SỬA 3: THÊM ACTION HỦY ĐƠN (TỪ USER)
            case "cancelOrder":
                try {
                    int orderId = Integer.parseInt(request.getParameter("orderId"));
                    String reason = request.getParameter("cancelReason");
                    
                    // Nếu lý do là "Khác", lấy text từ ô "finalCancelReason"
                    if ("Khác".equals(reason)) {
                        reason = request.getParameter("finalCancelReason");
                    }
                    
                    // Cập nhật trạng thái
                    orderDAO.updateOrderStatus(orderId, "Đã hủy (bởi User)");
                    
                    // Lưu lý do hủy
                    orderDAO.addOrderCancelReason(orderId, reason, "user");
                    
                    response.sendRedirect("OrderServlet?action=list");
                    
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    response.sendRedirect("OrderServlet?action=list");
                }
                break;
                
            // SỬA 4: THÊM ACTION CẬP NHẬT ĐỊA CHỈ
            case "updateAddress":
                try {
                    int orderId = Integer.parseInt(request.getParameter("orderId"));
                    String newName = request.getParameter("receiverName");
                    String newPhone = request.getParameter("receiverPhone");
                    String newAddress = request.getParameter("shippingAddress");
                    
                    // 1. Cập nhật địa chỉ
                    orderDAO.updateOrderAddress(orderId, newName, newPhone, newAddress);
                    // 2. Đặt lại trạng thái về "Chờ xác nhận"
                    orderDAO.updateOrderStatus(orderId, "Chờ xác nhận");
                    
                    response.sendRedirect("OrderServlet?action=list");
                    
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    response.sendRedirect("OrderServlet?action=list");
                }
                break;
        }
    }

    /**
     * Hàm private để xử lý logic tạo đơn hàng (Dùng cho cả 2 phương thức)
     * (Giữ nguyên hàm này)
     */
    private Order createOrder(int userId, String receiverName, String receiverPhone, String shippingAddress, 
                              String paymentMethod, String status, double totalAmount, List<CartItem> cartItems) {
        
        Order order = new Order();
        order.setUserId(userId);
        order.setTotalAmount(totalAmount);
        order.setReceiverName(receiverName);
        order.setReceiverPhone(receiverPhone);
        order.setShippingAddress(shippingAddress);
        order.setPaymentMethod(paymentMethod);
        order.setStatus(status);
        
        int orderId = orderDAO.addOrder(order);
        order.setOrderId(orderId);
        
        if(orderId > 0) {
            for(CartItem item : cartItems) {
                OrderDetail detail = new OrderDetail();
                detail.setOrderId(orderId);
                detail.setProductId(item.getProductId());
                detail.setQuantity(item.getQuantity());
                detail.setPrice(item.getProduct().getPrice());
                
                orderDAO.addOrderDetail(detail);
                cartDAO.removeCartItem(item.getId());
            }
        }
        return order;
    }
}