package com.demo.todo;

import org.springframework.web.bind.annotation.GetMapping;

public class PageController {
    @GetMapping("/")
    public String home() {
        return "index";
    }
}
