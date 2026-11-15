package com.hung.thuvien.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class XinChaoController {
    @GetMapping("/chao")
    public String xinchao(){
        return "Xin chao moi nguoi";
    }

    @GetMapping("/xin-chao")
    public Map<String, Object> chao(){
        return Map.of(
                "ungdung", "thuvien",
                "message", "",
                "success", true
        );
    }
}
