package controller;

import jakarta.servlet.http.HttpSession;
import model.CartItem;
import model.Order;
import model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import service.OrderService;

import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/checkout")
    public String checkoutPage(HttpSession session, Model model) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        User user = (User) session.getAttribute("user");

        model.addAttribute("cart", cart);
        model.addAttribute("user", user);
        return "order"; // order.html
    }

    @PostMapping("/place")
    public String placeOrder(@RequestParam String address,
                             HttpSession session,
                             Model model) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        User user = (User) session.getAttribute("user");

        if (cart == null || cart.isEmpty()) {
            model.addAttribute("error", "Giỏ hàng trống");
            return "order";
        }

        Order order = orderService.createOrder(user, address, cart);

        // xóa giỏ hàng
        session.removeAttribute("cart");

        model.addAttribute("order", order);
        return "order_success"; // trang thông báo thành công
    }
}
