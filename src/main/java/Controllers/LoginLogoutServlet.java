package Controllers;

import DAO.UserDAO;
import Models.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class LoginLogoutServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if(action != null && action.equals("logout")){
            HttpSession session = request.getSession(false); // Lấy session (không tạo mới)
            if (session != null) {
                session.invalidate(); // Hủy session
            }
            
            // SỬA LỖI Ở ĐÂY:
            // Chuyển hướng về trang chủ (ProductServlet) thay vì trang login
            response.sendRedirect(request.getContextPath() + "/ProductServlet");
            
        } else {
            // Nếu không có action (hoặc action khác), chuyển đến trang login
            request.getRequestDispatcher("/auth/login.jsp").forward(request,response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Filter đã set UTF-8, nhưng để đây cho chắc
        request.setCharacterEncoding("UTF-8"); 
        
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        
        // Dùng hàm đã sửa (getUserByPhoneAndPassword)
        User user = userDAO.getUserByPhoneAndPassword(phone, password);
        
        if(user != null){
            HttpSession session = request.getSession(); // Tạo session mới
            session.setAttribute("userId", user.getUserId());
            session.setAttribute("userRole", user.getRole());
            session.setAttribute("fullName", user.getFullName());
            
            if(user.getRole().equals("admin")){
                // Dùng contextPath
                response.sendRedirect(request.getContextPath() + "/AdminProductServlet");
            } else {
                // Dùng contextPath
                response.sendRedirect(request.getContextPath() + "/ProductServlet");
            }
        } else {
            // Dùng tên attribute đã sửa (errorMsg)
            request.setAttribute("errorMsg", "Sai số điện thoại hoặc mật khẩu!");
            request.getRequestDispatcher("/auth/login.jsp").forward(request,response);
        }
    }
}