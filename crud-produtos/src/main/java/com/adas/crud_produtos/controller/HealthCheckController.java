package com.adas.crud_produtos.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produtos")
public class HealthCheckController {

    @GetMapping("/healthCheck")
    public ResponseEntity <String> healthCheck() {
       return ResponseEntity.ok("API no ar!");
    }
}
