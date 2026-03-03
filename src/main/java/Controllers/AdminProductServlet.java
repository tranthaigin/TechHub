package Controllers;

import DAO.ProductDAO;
import Models.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class AdminProductServlet extends HttpServlet {

    private ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "add":
                request.getRequestDispatcher("/admin/product/add.jsp").forward(request, response);
                break;
            case "edit":
                int id = Integer.parseInt(request.getParameter("id"));
                Product p = productDAO.getProductById(id);
                request.setAttribute("product", p);
                request.getRequestDispatcher("/admin/product/edit.jsp").forward(request, response);
                break;
            case "delete":
                id = Integer.parseInt(request.getParameter("id"));
                productDAO.deleteProduct(id);
                response.sendRedirect("AdminProductServlet");
                break;
            default: // "list"
                String keyword = request.getParameter("keyword");
                String catIdRaw = request.getParameter("categoryId");
                List<Product> list;

                // ƯU TIÊN 1: Tìm kiếm theo tên
                if (keyword != null && !keyword.trim().isEmpty()) {
                     list = productDAO.searchProductsByName(keyword);
                     request.setAttribute("searchKeyword", keyword); // Gửi lại từ khóa để hiện trong ô input
                } 
                // ƯU TIÊN 2: Lọc theo danh mục
                else if (catIdRaw != null && !catIdRaw.isEmpty()) {
                    try {
                        int categoryId = Integer.parseInt(catIdRaw);
                        list = productDAO.getProductsByCategoryId(categoryId);
                        request.setAttribute("currentCategoryId", categoryId); // Để active tab
                    } catch (NumberFormatException e) {
                        list = productDAO.getAllProducts();
                    }
                } 
                // MẶC ĐỊNH: Lấy tất cả
                else {
                    list = productDAO.getAllProducts();
                }
                
                request.setAttribute("products", list);
                request.getRequestDispatcher("/admin/product/list.jsp").forward(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null) {
            action = "";
        }

        switch (action) {
            case "insert":
                Product p = new Product();
                p.setName(request.getParameter("name"));
                p.setPrice(Double.parseDouble(request.getParameter("price")));
                p.setStock(Integer.parseInt(request.getParameter("stock")));
                p.setCategoryId(Integer.parseInt(request.getParameter("categoryId")));
                p.setDescription(request.getParameter("description"));
                p.setImage(request.getParameter("image"));
                productDAO.addProduct(p);
                response.sendRedirect("AdminProductServlet");
                break;
            case "update":
                p = new Product();
                p.setProductId(Integer.parseInt(request.getParameter("id")));
                p.setName(request.getParameter("name"));
                p.setPrice(Double.parseDouble(request.getParameter("price")));
                p.setStock(Integer.parseInt(request.getParameter("stock")));
                p.setCategoryId(Integer.parseInt(request.getParameter("categoryId")));
                p.setDescription(request.getParameter("description"));
                p.setImage(request.getParameter("image"));
                productDAO.updateProduct(p);
                response.sendRedirect("AdminProductServlet");
                break;
        }
    }
}