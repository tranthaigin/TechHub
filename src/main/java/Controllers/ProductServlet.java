package Controllers;

import DAO.ProductDAO;
import Models.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter; // <-- THÊM IMPORT NÀY
import java.util.List;

public class ProductServlet extends HttpServlet {
    private ProductDAO productDAO = new ProductDAO();

    /**
     * Hàm helper để escape chuỗi JSON (tránh lỗi)
     * THÊM HÀM NÀY VÀO
     */
    private String escapeJson(String str) {
        if (str == null) {
            return "";
        }
        // Thay thế các ký tự đặc biệt
        return str.replace("\"", "\\\"")
                  .replace("\\", "\\\\") // Quan trọng: Phải thay thế backslash
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t")
                  .replace("\b", "\\b")
                  .replace("\f", "\\f");
    }

    // THAY THẾ TOÀN BỘ HÀM doGet
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8"); // Đảm bảo encoding
        
        String action = request.getParameter("action");
        if(action == null) {
            action = "list"; // Mặc định là trang chủ (8 sản phẩm hot)
        }
        
        List<Product> list;
        String pageTitle = "Sản phẩm";
        
        switch(action) {
            case "detail":
                int id = Integer.parseInt(request.getParameter("id"));
                Product p = productDAO.getProductById(id);
                request.setAttribute("product",p);
                request.getRequestDispatcher("/user/product-detail.jsp").forward(request,response);
                return; // Dừng lại
            
            case "search":
                String keyword = request.getParameter("keyword");
                list = productDAO.searchProductsByName(keyword);
                pageTitle = "Kết quả tìm kiếm cho: '" + keyword + "'";
                request.setAttribute("products", list);
                request.setAttribute("pageTitle", pageTitle);
                request.getRequestDispatcher("/user/index.jsp").forward(request,response);
                return; // Dừng lại
                
            case "category":
                try {
                    int categoryId = Integer.parseInt(request.getParameter("id"));
                    if (categoryId == 1) { // ĐIỆN THOẠI
                        request.setAttribute("iphoneList", productDAO.getProductsByBrandAndCategory("iPhone", 1));
                        request.setAttribute("samsungList", productDAO.getProductsByBrandAndCategory("Samsung", 1));
                        request.setAttribute("oppoList", productDAO.getProductsByBrandAndCategory("OPPO", 1));
                        request.setAttribute("realmeList", productDAO.getProductsByBrandAndCategory("Realme", 1));
                        String[] phoneBrands = {"iPhone", "Samsung", "OPPO", "Realme"};
                        request.setAttribute("otherList", productDAO.getOtherProductsByCategory(1, phoneBrands));
                        request.getRequestDispatcher("/user/phone-category.jsp").forward(request, response);
                    
                    } else if (categoryId == 2) { // LAPTOP
                        request.setAttribute("asusList", productDAO.getProductsByBrandAndCategory("ASUS", 2));
                        request.setAttribute("acerList", productDAO.getProductsByBrandAndCategory("Acer", 2));
                        request.setAttribute("hpList", productDAO.getProductsByBrandAndCategory("HP", 2));
                        request.setAttribute("lenovoList", productDAO.getProductsByBrandAndCategory("Lenovo", 2));
                        request.setAttribute("dellList", productDAO.getProductsByBrandAndCategory("Dell", 2));
                        String[] laptopBrands = {"ASUS", "Acer", "HP", "Lenovo", "Dell"};
                        request.setAttribute("otherList", productDAO.getOtherProductsByCategory(2, laptopBrands));
                        request.getRequestDispatcher("/user/laptop-category.jsp").forward(request, response);
                    
                    } else if (categoryId == 3) { // PHỤ KIỆN
                        request.setAttribute("sacList", productDAO.getProductsByBrandAndCategory("Sạc", 3));
                        request.setAttribute("phimList", productDAO.getProductsByBrandAndCategory("Bàn phím", 3));
                        request.setAttribute("chuotList", productDAO.getProductsByBrandAndCategory("Chuột", 3));
                        request.setAttribute("ngheList", productDAO.getProductsByBrandAndCategory("Tai nghe", 3));
                        String[] accBrands = {"Sạc", "Bàn phím", "Chuột", "Tai nghe"};
                        request.setAttribute("otherList", productDAO.getOtherProductsByCategory(3, accBrands));
                        request.getRequestDispatcher("/user/accessory-category.jsp").forward(request, response);
                    
                    } else {
                        response.sendRedirect(request.getContextPath() + "/ProductServlet");
                    }
                } catch (NumberFormatException e) {
                    response.sendRedirect(request.getContextPath() + "/ProductServlet"); // Về trang chủ
                }
                return; // Dừng lại

            case "all":
                List<Product> phones = productDAO.getProductsByCategoryId(1);
                List<Product> laptops = productDAO.getProductsByCategoryId(2);
                List<Product> accessories = productDAO.getProductsByCategoryId(3);
                
                request.setAttribute("phoneList", phones);
                request.setAttribute("laptopList", laptops);
                request.setAttribute("accessoryList", accessories);
                
                request.getRequestDispatcher("/user/all-products.jsp").forward(request, response);
                return; // Dừng lại

            // =========================================================
            // ACTION MỚI CHO TÌM KIẾM GỢI Ý
            // =========================================================
            case "suggest":
                keyword = request.getParameter("keyword");
                if (keyword != null && keyword.length() >= 2) {
                    // Dùng lại hàm searchProductsByName để lấy danh sách
                    // (Bạn có thể tạo hàm searchProductsByName(keyword, limit) để giới hạn 10 SP)
                    list = productDAO.searchProductsByName(keyword); 
                    
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    PrintWriter out = response.getWriter();
                    
                    // Xây dựng chuỗi JSON thủ công
                    StringBuilder json = new StringBuilder("[");
                    int count = 0;
                    for (int i = 0; i < list.size() && count < 10; i++) { // Giới hạn 10 sản phẩm
                        Product prod = list.get(i);
                        
                        if (count > 0) {
                            json.append(",");
                        }
                        
                        json.append("{");
                        // Sửa 1: Gửi "productId" thay vì "id" để khớp với JavaScript
                        json.append("\"productId\": ").append(prod.getProductId()).append(","); 
                        json.append("\"name\": \"").append(escapeJson(prod.getName())).append("\",");
                        json.append("\"price\": ").append(prod.getPrice()).append(",");
                        json.append("\"image\": \"").append(escapeJson(prod.getImage())).append("\"");
                        json.append("}");
                        count++;
                    }
                    json.append("]");
                    
                    out.print(json.toString());
                    out.flush();
                }
                return; // Dừng lại, không forward

            case "list":
            default:
                // Logic trang chủ mặc định (8 SP Hot)
                list = productDAO.getHotProducts();
                pageTitle = "Sản phẩm nổi bật";
                request.setAttribute("products",list);
                request.setAttribute("pageTitle", pageTitle);
                request.getRequestDispatcher("/user/index.jsp").forward(request,response);
                return; // Dừng lại
        }
    }
}