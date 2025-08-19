package controller;

import lombok.RequiredArgsConstructor;
import model.CartItem;
import model.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import service.ProductService;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/cart")
@SessionAttributes("cart") // Lưu giỏ hàng trong session
@RequiredArgsConstructor
public class CartController {

    private final ProductService productService;

    // Khởi tạo giỏ hàng nếu chưa có trong session
    @ModelAttribute("cart")
    public List<CartItem> initCart() {
        return new ArrayList<>();
    }

    // Hiển thị giỏ hàng
    @GetMapping
    public String showCart(@ModelAttribute("cart") List<CartItem> cart, Model model) {
        double total = cart.stream().mapToDouble(item -> item.getQuantity() * item.getProduct().getPrice()).sum();
        model.addAttribute("cart", cart);
        model.addAttribute("total", total);
        return "cart"; // cart.html
    }

    // Thêm sản phẩm vào giỏ
    @GetMapping("/add/{id}")
    public String addToCart(@PathVariable Long id,
                            @ModelAttribute("cart") List<CartItem> cart) {
        Product product = productService.getProductById(id);
        if (product != null) {
            // Kiểm tra nếu sản phẩm đã có trong giỏ thì tăng số lượng
            for (CartItem item : cart) {
                if (item.getProduct().getId().equals(product.getId())) {
                    item.setQuantity(item.getQuantity() + 1);
                    return "redirect:/cart";
                }
            }
            // Nếu chưa có thì thêm mới
            cart.add(new CartItem(product, 1));
        }
        return "redirect:/cart";
    }

    // Xóa sản phẩm khỏi giỏ
    @GetMapping("/remove/{id}")
    public String removeFromCart(@PathVariable Long id,
                                 @ModelAttribute("cart") List<CartItem> cart) {
        cart.removeIf(item -> item.getProduct().getId().equals(id));
        return "redirect:/cart";
    }
}
