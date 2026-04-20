package org.game.bai3_ss9;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    @PostMapping("/change-theme")
    public String changeTheme(
            @RequestParam("theme") String theme,
            HttpServletResponse response) {
        if (!theme.equals("dark") && !theme.equals("light")) {
            theme = "light";
        }
        Cookie cookie = new Cookie("theme", theme);
        cookie.setMaxAge(60 * 60 * 24 * 30);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        response.addCookie(cookie);
        return "redirect:theme";
    }
    @GetMapping("/theme")
    public String home(
            @CookieValue(value = "theme", defaultValue = "light")
            String theme,
            Model model) {
        if (!theme.equals("dark") && !theme.equals("light")) {
            theme = "light";
        }
        model.addAttribute("theme", theme);
        return "index";
    }
}
