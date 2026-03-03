package Controllers;

import DAO.UserDAO;
import Models.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class UserServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if(action==null) action="list";

        switch(action){
            case "edit":
                int id = Integer.parseInt(request.getParameter("id"));
                User user = userDAO.getUserById(id);
                request.setAttribute("user", user);
                request.getRequestDispatcher("/admin/user/edit.jsp").forward(request,response);
                break;
            case "delete":
                id = Integer.parseInt(request.getParameter("id"));
                userDAO.deleteUser(id);
                response.sendRedirect("UserServlet");
                break;
            default:
                List<User> list = userDAO.getAllUsers();
                request.setAttribute("users", list);
                request.getRequestDispatcher("/admin/user/list.jsp").forward(request,response);
                break;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if(action==null) action="";
        User u = new User();

        switch(action){
            case "register":
                String fullName = request.getParameter("fullName");
                String phone = request.getParameter("phone");
                String password = request.getParameter("password");
                String confirmPassword = request.getParameter("confirmPassword");

                if (!password.equals(confirmPassword)) {
                    request.setAttribute("errorMsg", "Mật khẩu xác nhận không khớp!");
                    request.getRequestDispatcher("/auth/register.jsp").forward(request, response);
                } else if (userDAO.phoneExists(phone)) {
                    request.setAttribute("errorMsg", "Số điện thoại này đã được sử dụng!");
                    request.getRequestDispatcher("/auth/register.jsp").forward(request, response);
                } else {
                    User newUser = new User();
                    newUser.setFullName(fullName);
                    newUser.setPhone(phone);
                    newUser.setPassword(password);
                    newUser.setRole("user"); // Mặc định role là user
                    userDAO.addUser(newUser);
                    // Đăng ký thành công, chuyển đến trang đăng nhập
                    response.sendRedirect("auth/login.jsp");
                }
                break;
            case "insert":
                u.setFullName(request.getParameter("fullName"));
                u.setPhone(request.getParameter("phone"));
                u.setPassword(request.getParameter("password"));
                u.setRole(request.getParameter("role"));
                userDAO.addUser(u);
                response.sendRedirect("UserServlet");
                break;
            case "update":
                u.setUserId(Integer.parseInt(request.getParameter("id")));
                u.setFullName(request.getParameter("fullName"));
                u.setPhone(request.getParameter("phone"));
                u.setPassword(request.getParameter("password"));
                u.setRole(request.getParameter("role"));
                userDAO.updateUser(u);
                response.sendRedirect("UserServlet");
                break;
        }
    }
}
