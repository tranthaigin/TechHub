package Models;

import java.util.Date;

public class OrderCancel {
    private int id;
    private int orderId;
    private String reason;
    private Date createdAt;
    
    // THÊM TRƯỜNG MỚI
    private String cancelledBy; // "user" hoặc "admin"

    public OrderCancel() {}

    // ... (Giữ nguyên các getter/setter cũ) ...

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
    
    // THÊM GETTER/SETTER MỚI
    public String getCancelledBy() {
        return cancelledBy;
    }

    public void setCancelledBy(String cancelledBy) {
        this.cancelledBy = cancelledBy;
    }
}