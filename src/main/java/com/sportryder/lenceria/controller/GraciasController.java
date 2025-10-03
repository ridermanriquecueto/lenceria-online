package com.sportryder.lenceria.controller;


import com.sportryder.lenceria.model.Pedido;
import com.sportryder.lenceria.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class GraciasController {

    @Autowired
    private PedidoRepository pedidoRepo;

    @GetMapping("/gracias/{id}")
    public String mostrarGracias(@PathVariable Long id, Model model) {
        Pedido pedido = pedidoRepo.findById(id).orElse(null);
        if (pedido != null) {
            model.addAttribute("pedido", pedido);
        } else {
            model.addAttribute("mensajeError", "No se encontró el comprobante del pedido. Si tienes dudas, contáctanos.");
        }
        return "gracias";
    }
}
