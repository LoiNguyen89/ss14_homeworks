package service.Imp;

import model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repo.OrderRepository;
import repo.ProductRepository;
import service.OrderService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Order createOrder(User user, String address, List<CartItem> cartItems) {
        double total = 0;
        List<OrderDetail> details = new ArrayList<>();

        Order order = new Order();
        order.setUser(user);
        order.setPhone(user.getPhone());
        order.setAddress(address);
        order.setCreatedAt(LocalDateTime.now());

        for (CartItem item : cartItems) {
            Product product = item.getProduct();

            // trừ stock
            if (product.getStock() < item.getQuantity()) {
                throw new RuntimeException("Sản phẩm " + product.getProductName() + " không đủ hàng.");
            }
            product.setStock(product.getStock() - item.getQuantity());
            productRepository.save(product);

            // tạo detail
            OrderDetail detail = OrderDetail.builder()
                    .order(order)
                    .product(product)
                    .quantity(item.getQuantity())
                    .price(product.getPrice())
                    .build();
            details.add(detail);

            total += product.getPrice() * item.getQuantity();
        }

        order.setTotalPrice(total);
        order.setOrderDetails(details);

        return orderRepository.save(order);
    }
}
