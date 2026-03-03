package Controllers;

import DAO.CartDAO;
import Models.CartItem;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class CartItemServlet extends HttpServlet {

    private CartDAO cartDAO = new CartDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            response.sendRedirect("CartServlet");
            return;
        }

        switch (action) {
            case "updateQuantity": {
                // SỬA 1: Di chuyển code lấy 'id' vào BÊN TRONG case
                int cartItemId = Integer.parseInt(request.getParameter("id"));
                int quantity = Integer.parseInt(request.getParameter("quantity"));
                cartDAO.updateCartItem(cartItemId, quantity);
                break;
            }
            case "remove": {
                // SỬA 1: Di chuyển code lấy 'id' vào BÊN TRONG case
                int cartItemId = Integer.parseInt(request.getParameter("id"));
                cartDAO.removeCartItem(cartItemId);
                break;
            }

            // SỬA 2: Thêm "case" cho hành động "updateAll" từ cart.jsp
            case "updateAll": {
                // Lấy tất cả tên tham số (ví dụ: "action", "quantity_1", "quantity_5"...)
                java.util.Enumeration<String> paramNames = request.getParameterNames();

                while (paramNames.hasMoreElements()) {
                    String paramName = paramNames.nextElement();

                    // Nếu tên tham số bắt đầu bằng "quantity_"
                    if (paramName.startsWith("quantity_")) {
                        try {
                            // Cắt chuỗi "quantity_" (dài 9 ký tự) để lấy ID
                            int cartItemId = Integer.parseInt(paramName.substring(9));

                            // Lấy giá trị của tham số đó (số lượng mới)
                            int quantity = Integer.parseInt(request.getParameter(paramName));

                            // Cập nhật item này
                            cartDAO.updateCartItem(cartItemId, quantity);

                        } catch (NumberFormatException e) {
                            // Bỏ qua nếu tham số không hợp lệ
                            e.printStackTrace();
                        }
                    }
                }
                break;
            }
        }

        // Sau khi làm xong, quay lại trang giỏ hàng
        response.sendRedirect("CartServlet");
    }
}
