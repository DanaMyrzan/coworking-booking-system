package com.coworking.controller;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api")
public class HealthController {
    @GetMapping("/health")
    public String  getHealth(){
        return "UP";
    }


}
