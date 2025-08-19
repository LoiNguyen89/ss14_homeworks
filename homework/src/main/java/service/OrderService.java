package service;

import model.CartItem;
import model.Order;
import model.User;

import java.util.List;

public interface OrderService {
    Order createOrder(User user, String address, List<CartItem> cartItems);
}
