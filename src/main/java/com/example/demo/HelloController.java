package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // 👈 告訴 Spring Boot：我是外場櫃檯！
public class HelloController {

    @GetMapping("/hello") // 👈 規定：只要有人輸入 /hello 網址，就由我服務
    public String sayHello() {
        return "Hello World! 下週工作我準備好了！";
    }
}