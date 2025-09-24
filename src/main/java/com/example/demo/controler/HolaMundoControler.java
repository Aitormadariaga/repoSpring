package com.example.demo.controler;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/example")

public class HolaMundoControler {
    
    @GetMapping("/holamundo")
    public String holaMundo() {
        return "holaMundo";
    }
    
    @GetMapping("/adiosmundo")
    public String adiosMundo() {
        return "adiosMundo";
    }
}
