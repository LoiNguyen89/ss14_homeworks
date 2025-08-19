package controller;

import lombok.RequiredArgsConstructor;
import model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import service.UserService;

import jakarta.servlet.http.HttpSession;
import java.util.Optional;

@Controller
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("user", new User());
        return "views/login";
    }

    @PostMapping("/login")
    public String doLogin(@ModelAttribute("user") User user, HttpSession session, Model model) {
        Optional<User> loggedIn = userService.login(user.getUsername(), user.getPassword());
        if (loggedIn.isPresent()) {
            session.setAttribute("currentUser", loggedIn.get());
            if (loggedIn.get().getRole() == User.Role.ADMIN) {
                return "redirect:/admin/home";
            } else {
                return "redirect:/user/home";
            }
        }
        model.addAttribute("error", "Sai tài khoản hoặc mật khẩu!");
        return "views/login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/auth/login?logout=true";
    }
}
