package com.sportryder.lenceria.controller;

import com.sportryder.lenceria.model.Producto;
import com.sportryder.lenceria.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/productos")
public class AdminProductoController {

    private final ProductoService productoService;

    public AdminProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // LISTAR TODOS
    @GetMapping
    public String listar(Model model) {
        var listaProductos = productoService.findAll();
        model.addAttribute("productos", listaProductos); 
        return "admin/productos";
    }

    // NUEVO PRODUCTO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto", new Producto());
        return "admin/form-producto"; // debe existir form-producto.html
    }

    // GUARDAR PRODUCTO
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Producto producto) {
        productoService.save(producto);
        return "redirect:/admin/productos";
    }

    // EDITAR PRODUCTO
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        return productoService.findById(id)
                .map(producto -> {
                    model.addAttribute("producto", producto);
                    return "admin/form-producto";
                })
                .orElse("redirect:/admin/productos"); // si no existe redirige
    }

    // ELIMINAR PRODUCTO
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        productoService.deleteById(id);
        return "redirect:/admin/productos";
    }
}
