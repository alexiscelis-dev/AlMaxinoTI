package com.almaximoti.producto.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/productos")
    public String listarProductos() {
        return "ProductosTemplate";
    }

}