package com.sportryder.lenceria.controller;

import com.sportryder.lenceria.model.Producto;
import com.sportryder.lenceria.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.Optional; // Necesario para trabajar con findById!

@Controller
@RequestMapping("/catalogo") 
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // 1. LISTAR PRODUCTOS (Mapea a /catalogo)
    @GetMapping
    public String listar(Model model, jakarta.servlet.http.HttpSession session) {
        var productos = productoService.findAll(); 
        model.addAttribute("productos", productos);
        // Calcular la cantidad total de productos en el carrito
        java.util.List<com.sportryder.lenceria.model.ItemCarrito> carrito = (java.util.List<com.sportryder.lenceria.model.ItemCarrito>) session.getAttribute("carrito");
        int carritoCantidad = 0;
        if (carrito != null) {
            for (com.sportryder.lenceria.model.ItemCarrito item : carrito) {
                carritoCantidad += item.getCantidad();
            }
        }
        model.addAttribute("carritoCantidad", carritoCantidad);
        return "catalogo"; 
    }

    // 2. DETALLE DE UN PRODUCTO (Mapea a /catalogo/detalle/{id})
    @GetMapping("/detalle/{id}") 
    public String detalle(@PathVariable Long id, Model model) {
        
        // Intenta encontrar el producto por ID. Si no existe, devuelve null.
        Producto producto = productoService.findById(id).orElse(null);
        
        if (producto == null) {
            // Si no se encuentra el producto, redirige al listado
            return "redirect:/catalogo"; 
        }
        
        model.addAttribute("producto", producto);
        return "detalle-producto"; 
    }
}