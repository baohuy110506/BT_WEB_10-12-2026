package vn.iotstar.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"/", "/home"})
    public String home() {
        return "home";
    }

    @GetMapping("/admin/categories")
    public String categories() {
        return "admin/categories";
    }

    @GetMapping("/admin/products")
    public String products() {
        return "admin/products";
    }

    @GetMapping("/admin/accounts")
    public String accounts() {
        return "admin/accounts";
    }

    @GetMapping("/admin/dashboard")
    public String dashboard() {
        return "admin/dashboard";
    }
}
