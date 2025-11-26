package com.example.product_service.controller;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
/**
 *
 * @author Helios
 */

@RestController
@RequestMapping("/products")
public class ProductController {

    @GetMapping("/")
    public String getProduct() {
        return "Test Product";
    }
}
