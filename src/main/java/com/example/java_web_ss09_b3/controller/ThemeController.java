package com.example.java_web_ss09_b3.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ThemeController {
    @PostMapping("/change-theme")
    public String changeTheme(
            @RequestParam("theme") String theme,
            HttpServletResponse response
    ) {
        if (!theme.equals("light") && !theme.equals("dark")) {
            theme = "light";
        }

        Cookie cookie = new Cookie("theme", theme);

        cookie.setMaxAge(30 * 24 * 60 * 60); // 30 ngày
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setSecure(false); // true nếu dùng HTTPS

        response.addCookie(cookie);

        return "redirect:/";
    }
    @GetMapping("/")
    public String home(HttpServletRequest request, Model model) {

        String theme = "light"; // default

        Cookie[] cookies = request.getCookies();

        if (cookies != null) {
            for (Cookie c : cookies) {
                if ("theme".equals(c.getName())) {

                    String value = c.getValue();

                    // validate tránh bị sửa cookie
                    if ("dark".equals(value)) {
                        theme = "dark";
                    } else {
                        theme = "light";
                    }
                }
            }
        }

        model.addAttribute("theme", theme);

        return "home-page";
    }
}