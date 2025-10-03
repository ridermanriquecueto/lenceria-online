package com.sportryder.lenceria.controller;

import com.sportryder.lenceria.model.Pedido;
import com.sportryder.lenceria.service.PedidoService; // ¡Importar la capa de servicio!
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/pedidos")
public class AdminPedidoController {

    private final PedidoService pedidoService; // Usar el Servicio

    // Inyección de dependencias por constructor
    public AdminPedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // 1. LISTAR TODOS LOS PEDIDOS
    // GET /admin/pedidos
    @GetMapping
    public String listarPedidos(Model model) {
        model.addAttribute("pedidos", pedidoService.findAll());
        return "admin/pedidos";
    }

    // 2. VER DETALLE DE UN PEDIDO
    // GET /admin/pedidos/{id}
    @GetMapping("/{id}")
    public String verPedido(@PathVariable Long id, Model model) {
        // Usa findById del servicio (o un método que asegure que trae los detalles)
        Pedido pedido = pedidoService.findById(id).orElse(null);
        
        if (pedido == null) {
            // Si el ID no existe, redirigir a la lista
            return "redirect:/admin/pedidos";
        }
        
        model.addAttribute("pedido", pedido);
        return "admin/pedido-detalle"; // Carga la vista de detalle
    }

    // 3. ACTUALIZAR ESTADO DEL PEDIDO (Mapeo POST recomendado)
    // POST /admin/pedidos/actualizar-estado
    @PostMapping("/actualizar-estado")
    public String actualizarEstado(@RequestParam Long id, @RequestParam String nuevoEstado) {
        Pedido pedido = pedidoService.findById(id).orElse(null);
        
        if (pedido != null) {
            pedido.setEstado(nuevoEstado);
            pedidoService.save(pedido); // Guardar el cambio a través del servicio
            
            // Redirigir al detalle del pedido actualizado
            return "redirect:/admin/pedidos/" + id;
        }
        
        return "redirect:/admin/pedidos";
    }

    // 4. ELIMINAR PEDIDO
    // GET /admin/pedidos/eliminar/{id}
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        pedidoService.deleteById(id);
        return "redirect:/admin/pedidos";
    }
}