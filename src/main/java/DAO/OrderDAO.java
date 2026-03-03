package DAO;

import Models.Order;
import Models.OrderCancel;
import Models.OrderDetail;
import Models.Product;
import Utils.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {

    // Thêm đơn hàng
    public int addOrder(Order order) {
        String sql = "INSERT INTO [Order](userId, totalAmount, receiverName, receiverPhone, shippingAddress, paymentMethod, status) VALUES(?,?,?,?,?,?,?)";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, order.getUserId());
            ps.setDouble(2, order.getTotalAmount());
            ps.setString(3, order.getReceiverName());
            ps.setString(4, order.getReceiverPhone());
            ps.setString(5, order.getShippingAddress());
            ps.setString(6, order.getPaymentMethod());
            ps.setString(7, order.getStatus());
            ps.executeUpdate();
            try(ResultSet rs = ps.getGeneratedKeys()) {
                if(rs.next()) return rs.getInt(1);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Thêm chi tiết đơn hàng
    public void addOrderDetail(OrderDetail detail) {
        String sql = "INSERT INTO OrderDetail(orderId, productId, quantity, price) VALUES(?,?,?,?)";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, detail.getOrderId());
            ps.setInt(2, detail.getProductId());
            ps.setInt(3, detail.getQuantity());
            ps.setDouble(4, detail.getPrice());
            ps.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }

    // Lấy danh sách đơn hàng theo user
    public List<Order> getOrdersByUser(int userId) {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT * FROM [Order] WHERE userId=?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try(ResultSet rs = ps.executeQuery()) {
                while(rs.next()) {
                    Order o = new Order();
                    o.setOrderId(rs.getInt("orderId"));
                    o.setUserId(rs.getInt("userId"));
                    o.setTotalAmount(rs.getDouble("totalAmount"));
                    o.setReceiverName(rs.getString("receiverName"));
                    o.setReceiverPhone(rs.getString("receiverPhone"));
                    o.setShippingAddress(rs.getString("shippingAddress"));
                    o.setPaymentMethod(rs.getString("paymentMethod"));
                    o.setStatus(rs.getString("status"));
                    o.setOrderDate(rs.getTimestamp("orderDate"));
                    list.add(o);
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Cập nhật trạng thái đơn hàng
    public void updateOrderStatus(int orderId, String status) {
        String sql = "UPDATE [Order] SET status=? WHERE orderId=?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, orderId);
            ps.executeUpdate();
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
    public List<Order> getAllOrders() {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT * FROM [Order] ORDER BY orderDate DESC";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while(rs.next()) {
                Order o = new Order();
                o.setOrderId(rs.getInt("orderId"));
                o.setUserId(rs.getInt("userId"));
                o.setTotalAmount(rs.getDouble("totalAmount"));
                o.setReceiverName(rs.getString("receiverName"));
                o.setReceiverPhone(rs.getString("receiverPhone"));
                o.setShippingAddress(rs.getString("shippingAddress"));
                o.setPaymentMethod(rs.getString("paymentMethod"));
                o.setStatus(rs.getString("status"));
                o.setOrderDate(rs.getTimestamp("orderDate"));
                list.add(o);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Lấy đơn hàng theo ID (cho admin)
    public Order getOrderById(int orderId) {
        String sql = "SELECT * FROM [Order] WHERE orderId=?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    Order o = new Order();
                    o.setOrderId(rs.getInt("orderId"));
                    o.setUserId(rs.getInt("userId"));
                    o.setTotalAmount(rs.getDouble("totalAmount"));
                    o.setReceiverName(rs.getString("receiverName"));
                    o.setReceiverPhone(rs.getString("receiverPhone"));
                    o.setShippingAddress(rs.getString("shippingAddress"));
                    o.setPaymentMethod(rs.getString("paymentMethod"));
                    o.setStatus(rs.getString("status"));
                    o.setOrderDate(rs.getTimestamp("orderDate"));
                    return o;
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Xóa đơn hàng (cho admin) - Cần xóa OrderDetail trước
    public void deleteOrder(int orderId) {
        String sqlDetail = "DELETE FROM OrderDetail WHERE orderId=?";
        String sqlOrder = "DELETE FROM [Order] WHERE orderId=?";
        try(Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false); // Bắt đầu Transaction
            
            try(PreparedStatement psDetail = conn.prepareStatement(sqlDetail)) {
                 psDetail.setInt(1, orderId);
                 psDetail.executeUpdate();
            }
            
            try(PreparedStatement psOrder = conn.prepareStatement(sqlOrder)) {
                 psOrder.setInt(1, orderId);
                 psOrder.executeUpdate();
            }
            
            conn.commit(); // Hoàn tất
            
        } catch(SQLException e) {
            e.printStackTrace();
            // Cần rollback ở đây
        }
    }
    public List<OrderDetail> getOrderDetailsByOrderId(int orderId) {
        List<OrderDetail> list = new ArrayList<>();
        // JOIN với bảng Product để lấy tên và ảnh
        String sql = "SELECT od.*, p.name, p.image " +
                     "FROM OrderDetail od " +
                     "JOIN Product p ON od.productId = p.id " +
                     "WHERE od.orderId = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, orderId);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    // 1. Lấy thông tin OrderDetail
                    OrderDetail detail = new OrderDetail();
                    detail.setOrderDetailId(rs.getInt("orderDetailId"));
                    detail.setOrderId(rs.getInt("orderId"));
                    detail.setProductId(rs.getInt("productId"));
                    detail.setQuantity(rs.getInt("quantity"));
                    detail.setPrice(rs.getDouble("price"));
                    
                    // 2. Lấy thông tin Product
                    Product p = new Product();
                    p.setProductId(rs.getInt("productId"));
                    p.setName(rs.getString("name"));
                    p.setImage(rs.getString("image"));
                    
                    // 3. Gán Product vào OrderDetail
                    detail.setProduct(p);
                    
                    list.add(detail);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
     public void addOrderCancelReason(int orderId, String reason, String cancelledBy) {
        // Xóa lý do cũ nếu có, để đảm bảo chỉ có 1 lý do
        String deleteSql = "DELETE FROM OrderCancel WHERE orderId = ?";
        String insertSql = "INSERT INTO OrderCancel (orderId, reason, cancelledBy) VALUES (?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection()) {
            // Xóa
            try (PreparedStatement psDelete = conn.prepareStatement(deleteSql)) {
                psDelete.setInt(1, orderId);
                psDelete.executeUpdate();
            }
            // Thêm mới
            try (PreparedStatement psInsert = conn.prepareStatement(insertSql)) {
                psInsert.setInt(1, orderId);
                psInsert.setString(2, reason);
                psInsert.setString(3, cancelledBy);
                psInsert.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * THÊM HÀM MỚI 2: Lấy thông tin hủy đơn (nếu có)
     */
    public OrderCancel getOrderCancelReason(int orderId) {
        String sql = "SELECT * FROM OrderCancel WHERE orderId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    OrderCancel cancelInfo = new OrderCancel();
                    cancelInfo.setOrderId(rs.getInt("orderId"));
                    cancelInfo.setReason(rs.getString("reason"));
                    cancelInfo.setCancelledBy(rs.getString("cancelledBy"));
                    cancelInfo.setCreatedAt(rs.getTimestamp("createdAt"));
                    return cancelInfo;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Không tìm thấy lý do
    }
    
    /**
     * THÊM HÀM MỚI 3: Cập nhật thông tin nhận hàng (cho user)
     */
    public void updateOrderAddress(int orderId, String receiverName, String receiverPhone, String shippingAddress) {
        String sql = "UPDATE [Order] SET receiverName = ?, receiverPhone = ?, shippingAddress = ? WHERE orderId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, receiverName);
            ps.setString(2, receiverPhone);
            ps.setString(3, shippingAddress);
            ps.setInt(4, orderId);
            ps.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
