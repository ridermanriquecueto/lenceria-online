package com.sportryder.lenceria.controller;

import com.sportryder.lenceria.model.Sucursal;
import com.sportryder.lenceria.service.SucursalService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/sucursales")
public class SucursalController {

    private final SucursalService sucursalService;

    public SucursalController(SucursalService sucursalService) {
        this.sucursalService = sucursalService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("sucursales", sucursalService.listarTodos());
        return "admin/sucursales";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("sucursal", new Sucursal());
        return "admin/form-sucursal";
    }

    @PostMapping
    public String guardar(@ModelAttribute Sucursal sucursal) {
        sucursalService.guardar(sucursal);
        return "redirect:/admin/sucursales";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("sucursal", sucursalService.obtenerPorId(id));
        return "admin/form-sucursal";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        sucursalService.eliminar(id);
        return "redirect:/admin/sucursales";
    }
}
