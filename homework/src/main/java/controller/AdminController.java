package controller;

import jakarta.servlet.http.HttpSession;
import model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {
    @GetMapping("/admin/home")
    public String adminHome(HttpSession session, Model model) {
        User current = (User) session.getAttribute("currentUser");
        if (current == null || current.getRole() != User.Role.ADMIN) {
            return "redirect:/auth/login";
        }
        model.addAttribute("username", current.getUsername());
        return "views/admin-home";
    }
}
