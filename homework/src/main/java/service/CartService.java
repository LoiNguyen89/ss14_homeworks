package service;

import model.CartItem;
import model.Product;

import java.util.List;

public interface CartService {
    void addToCart(Product product);
    void removeFromCart(Long productId);
    void updateQuantity(Long productId, int quantity);
    List<CartItem> getCartItems();
    double getTotalPrice();
    void clearCart();
}
