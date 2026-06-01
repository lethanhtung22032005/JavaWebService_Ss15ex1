package re.ss15ex1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {

    @GetMapping("/")
    public String home() {
        return "Welcome to SmartRetail Hub Homepage";
    }

    @GetMapping("/public/products")
    public String getPublicProducts() {
        return "List of public products";
    }

    @GetMapping("/admin/orders")
    public String getOrders() {
        return "List of all orders (ADMIN only)";
    }

    @GetMapping("/user/profile")
    public String userProfile() {
        return "User Profile Page";
    }
}

//http://localhost:8080/
//http://localhost:8080/public/products
//http://localhost:8080/user/profile
//user password
//http://localhost:8080/admin/orders