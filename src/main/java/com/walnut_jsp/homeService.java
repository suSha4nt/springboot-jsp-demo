package com.walnut_jsp;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class homeService {

    @GetMapping("/home")
    public String home() {
        return "home";
    }
}
