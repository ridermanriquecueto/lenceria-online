package com.sportryder.lenceria.controller;

import com.sportryder.lenceria.service.ProductoService;
import com.sportryder.lenceria.model.Producto; // Importación necesaria para la lista de productos
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List; // Necesario para manejar la lista de productos

@Controller
public class HomeController {

    // Necesitarás inyectar el CarritoService aquí si quieres la cantidad dinámica
    // private final CarritoService carritoService; 
    private final ProductoService productoService; 

    // Inyección de dependencias del servicio
    public HomeController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // 1. PÁGINA DE INICIO (INDEX)
    @GetMapping("/")
    public String index(Model model) {
        
        // 1. Obtener productos destacados
        // Se asume que findFeaturedProducts() devuelve List<Producto>
        model.addAttribute("featuredProducts", productoService.findFeaturedProducts());

        // 2. Obtener productos en oferta
        // Se asume que findOnSaleProducts() devuelve List<Producto>
        model.addAttribute("onSaleProducts", productoService.findOnSaleProducts());

        // Opcional: Obtener una pequeña selección de productos en general si es necesario
        // Se asume que findAll() devuelve List<Producto>
        model.addAttribute("latestProducts", productoService.findAll().stream().limit(8).toList()); 

        // 3. FIX CRÍTICO: Agregar la cantidad del carrito
        // El HTML requiere la variable ${carritoCantidad}. Si falta, lanza Error 500.
        // Colocamos '0' como valor temporal.
        model.addAttribute("carritoCantidad", 0); 

        return "index";
    }

    // 2. Otras rutas públicas si las necesitas 
}
