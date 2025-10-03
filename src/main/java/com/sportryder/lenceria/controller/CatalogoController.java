package com.sportryder.lenceria.controller;

import com.sportryder.lenceria.model.Producto;
import com.sportryder.lenceria.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping; // Lo añadimos por si queremos usarlo de forma temporal

import java.util.List;

@Controller
// Si este controlador no se va a usar para otras cosas,
// podríamos eliminarlo. Como está causando conflicto,
// lo remapeamos a una ruta temporal o de solo prueba:
@RequestMapping("/catalogo-backup") 
public class CatalogoController {

    private final ProductoService productoService;

    public CatalogoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // El mapeo ha sido movido a nivel de clase o cambiado para evitar el conflicto
    // Si queremos mantener el método, le damos una ruta única:
    @GetMapping("/vista") // Ahora mapea a /catalogo-backup/vista
    public String verCatalogo(Model model) {
        List<Producto> productos = productoService.findAll();
        model.addAttribute("productos", productos);
        return "catalogo"; // catalogo.html
    }
}
