package Controllers;

import DAO.CartDAO;
import DAO.ProductDAO;
import Models.Cart;
import Models.CartItem;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class CartServlet extends HttpServlet {
    private CartDAO cartDAO = new CartDAO();
    private ProductDAO productDAO = new ProductDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");
        if(userId == null){
            response.sendRedirect("auth/login.jsp");
            return;
        }
        String action = request.getParameter("action");
        if(action==null) action="view";
        
        // Lấy giỏ hàng của user
        Cart cart = cartDAO.getCartByUserId(userId);
        int cartId;
        
        // Nếu user chưa có giỏ hàng, tạo mới
        if(cart == null) {
            cartId = cartDAO.addCart(userId);
            if(cartId == 0) { // Xử lý lỗi nếu không tạo được cart
                 response.getWriter().println("Lỗi tạo giỏ hàng!");
                 return;
            }
        } else {
            cartId = cart.getId();
        }

        switch(action){
            case "add":
                int productId = Integer.parseInt(request.getParameter("productId"));
                
                // Kiểm tra sản phẩm đã có trong giỏ hàng chưa
                CartItem existingItem = cartDAO.getCartItemByProduct(cartId, productId);
                
                if(existingItem != null) {
                    // Nếu có, tăng số lượng
                    int newQuantity = existingItem.getQuantity() + 1;
                    cartDAO.updateCartItem(existingItem.getId(), newQuantity); // Dùng tên đã sửa
                } else {
                    // Nếu chưa, tạo CartItem mới
                    CartItem newItem = new CartItem();
                    newItem.setCartId(cartId);
                    newItem.setProductId(productId);
                    newItem.setQuantity(1);
                    newItem.setSelected(true); // Mặc định
                    cartDAO.addCartItem(newItem);
                }
                response.sendRedirect("CartServlet");
                break;
            case "remove":
                int cartItemId = Integer.parseInt(request.getParameter("id"));
                cartDAO.removeCartItem(cartItemId); // Dùng tên đã sửa
                response.sendRedirect("CartServlet");
                break;
            case "update":
                cartItemId = Integer.parseInt(request.getParameter("id"));
                int quantity = Integer.parseInt(request.getParameter("quantity"));
                cartDAO.updateCartItem(cartItemId, quantity); // Dùng tên đã sửa
                response.sendRedirect("CartServlet");
                break;
            default: // action="view"
                // Lấy danh sách item (đã JOIN với product)
                List<CartItem> list = cartDAO.getCartItems(cartId);
                request.setAttribute("cartItems", list);
                request.getRequestDispatcher("/user/cart.jsp").forward(request,response);
                break;
        }
    }
}
