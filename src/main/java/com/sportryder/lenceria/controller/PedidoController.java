package com.sportryder.lenceria.controller;

// Se eliminan los imports de ModelAttribute, RequestMapping, etc.,
// ya que ya no se usan en este controlador simplificado.
import com.sportryder.lenceria.service.PedidoService;
import com.sportryder.lenceria.service.ProductoService;
import org.springframework.stereotype.Controller;

@Controller
// ¡IMPORTANTE! Se eliminó el @RequestMapping("/checkout") que causaba el conflicto.
public class PedidoController { 

    private final PedidoService pedidoService;
    private final ProductoService productoService;

    public PedidoController(PedidoService pedidoService, ProductoService productoService) {
        this.pedidoService = pedidoService;
        this.productoService = productoService;
    }

    // Se eliminan todos los métodos @GetMapping y @PostMapping que apuntaban a /checkout.
    
    // Aquí puedes implementar métodos para la administración de pedidos (admin/listado, etc.)
}