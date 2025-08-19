package controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import service.CategoryService;
import service.ProductService;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final ProductService productService;
    private final CategoryService categoryService;

    @GetMapping("/")
    public String homePage(@RequestParam(required = false) String keyword,
                           @RequestParam(required = false) Long categoryId,
                           Model model) {

        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("products", productService.searchProducts(keyword, categoryId));
        model.addAttribute("selectedCategory", categoryId);
        model.addAttribute("keyword", keyword);

        return "home"; // home.html
    }
}
