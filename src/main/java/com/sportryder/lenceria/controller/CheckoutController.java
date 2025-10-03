package com.sportryder.lenceria.controller;

import com.sportryder.lenceria.model.Pedido;
import com.sportryder.lenceria.model.PedidoDetalle;
import com.sportryder.lenceria.model.Producto;
import com.sportryder.lenceria.repository.PedidoRepository;
import com.sportryder.lenceria.repository.ProductoRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import com.sportryder.lenceria.model.ItemCarrito;

@Controller
public class CheckoutController {

    private final ProductoRepository productoRepo;
    private final PedidoRepository pedidoRepo;

    public CheckoutController(ProductoRepository productoRepo, PedidoRepository pedidoRepo) {
        this.productoRepo = productoRepo;
        this.pedidoRepo = pedidoRepo;
    }

    @GetMapping("/checkout")
    public String mostrarCheckout(HttpSession session, Model model) {
        List<ItemCarrito> carrito = (List<ItemCarrito>) session.getAttribute("carrito");
        if (carrito == null) carrito = new ArrayList<>();

        List<PedidoDetalle> detalles = new ArrayList<>();
        double total = 0;
        int carritoCantidad = 0;

        for (ItemCarrito item : carrito) {
            Producto productoActual = productoRepo.findById(item.getProducto().getId()).orElse(null);
            if (productoActual != null) {
                PedidoDetalle detalle = new PedidoDetalle();
                detalle.setProducto(productoActual);
                detalle.setCantidad(item.getCantidad());
                detalle.setSubtotal(productoActual.getPrecio() * item.getCantidad());
                detalles.add(detalle);
                total += detalle.getSubtotal();
                carritoCantidad += item.getCantidad();
            }
        }

        model.addAttribute("detalles", detalles);
        model.addAttribute("total", total);
        model.addAttribute("carritoCantidad", carritoCantidad);

        return "checkout";
    }

    @PostMapping("/checkout")
    public String procesarCheckout(Pedido pedido, HttpSession session, RedirectAttributes redirectAttributes, Model model) {
        List<ItemCarrito> carrito = (List<ItemCarrito>) session.getAttribute("carrito");
        if (carrito == null || carrito.isEmpty()) {
            redirectAttributes.addFlashAttribute("mensajeError", "El carrito está vacío. Agregue productos antes de finalizar la compra.");
            return "redirect:/carrito";
        }

        List<PedidoDetalle> detalles = new ArrayList<>();
        double total = 0;
        boolean sinStock = false;
        StringBuilder productosSinStock = new StringBuilder();

        for (ItemCarrito item : carrito) {
            if (item.getProducto() == null || item.getProducto().getId() == null) {
                continue; // ignora productos nulos
            }
            Producto producto = productoRepo.findById(item.getProducto().getId()).orElse(null);
            if (producto == null) {
                continue; // ignora productos que ya no existen
            }
            if (producto.getStock() < item.getCantidad()) {
                sinStock = true;
                productosSinStock.append(producto.getNombre()).append(", ");
                continue;
            }
            PedidoDetalle detalle = new PedidoDetalle();
            detalle.setProducto(producto);
            detalle.setCantidad(item.getCantidad());
            detalle.setSubtotal(producto.getPrecio() * item.getCantidad());
            detalle.setPedido(pedido);
            detalles.add(detalle);
            total += detalle.getSubtotal();
        }

        if (detalles.isEmpty()) {
            redirectAttributes.addFlashAttribute("mensajeError", "No se pudo procesar el pedido porque uno o más productos ya no están disponibles. Por favor revisa tu carrito.");
            return "redirect:/carrito";
        }

        if (sinStock) {
            String mensaje = "No hay stock suficiente para: " + productosSinStock.substring(0, productosSinStock.length() - 2) + ". Modifique su pedido.";
            redirectAttributes.addFlashAttribute("mensajeError", mensaje);
            return "redirect:/checkout";
        }

        // Descontar stock y guardar pedido
        for (PedidoDetalle detalle : detalles) {
            Producto producto = detalle.getProducto();
            producto.setStock(producto.getStock() - detalle.getCantidad());
            productoRepo.save(producto);
        }

        pedido.setDetalles(detalles);
        pedido.setTotal(total);
        pedido.setEstado("PENDIENTE");

    pedidoRepo.save(pedido);

    // Limpiar carrito
    session.removeAttribute("carrito");

    // Redirigir a la página de comprobante robusto por ID
    return "redirect:/gracias/" + pedido.getId();
    }
}