package Models;

public class CartItem {
    private int id;
    private int cartId;
    private int productId;
    private int quantity;
    private boolean selected;
    
    // THÊM TRƯỜNG NÀY ĐỂ LƯU THÔNG TIN SẢN PHẨM
    private Product product;

    public CartItem() {}
    
    // ... (Giữ nguyên các getter/setter cũ của bạn cho id, cartId, v.v...) ...

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }
    
    // THÊM GETTER VÀ SETTER NÀY
    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}