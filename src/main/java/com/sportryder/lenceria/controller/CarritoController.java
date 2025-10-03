package com.sportryder.lenceria.controller;

import com.sportryder.lenceria.model.ItemCarrito;
import com.sportryder.lenceria.model.Producto;
import com.sportryder.lenceria.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Controller
public class CarritoController {

    @Autowired
    private ProductoService productoService;

    // Mostrar carrito
    @GetMapping("/carrito")
    public String mostrarCarrito(HttpSession session, Model model) {
        List<ItemCarrito> carrito = (List<ItemCarrito>) session.getAttribute("carrito");
        if (carrito == null) carrito = new ArrayList<>();
        // Sincronizar precios y stock actuales desde la base de datos
        double totalCarrito = 0;
        int carritoCantidad = 0;
        List<ItemCarrito> carritoActualizado = new ArrayList<>();
        List<String> erroresStock = new ArrayList<>();
        boolean hayErrorStock = false;
        for (ItemCarrito item : carrito) {
            Producto productoActual = productoService.findById(item.getProducto().getId()).orElse(null);
            if (productoActual != null) {
                // Actualiza el precio y el stock en el objeto producto del item
                item.getProducto().setPrecio(productoActual.getPrecio());
                item.getProducto().setStock(productoActual.getStock());
                if (item.getCantidad() > productoActual.getStock() || productoActual.getStock() == 0) {
                    erroresStock.add("No hay stock suficiente para: " + productoActual.getNombre());
                    hayErrorStock = true;
                } else {
                    totalCarrito += item.getCantidad() * productoActual.getPrecio();
                    carritoCantidad += item.getCantidad();
                }
                carritoActualizado.add(item);
            }
        }
        // Actualiza el carrito en sesión por si hubo cambios
        session.setAttribute("carrito", carritoActualizado);
        model.addAttribute("carrito", carritoActualizado);
        model.addAttribute("carritoCantidad", carritoCantidad);
        model.addAttribute("totalCarrito", totalCarrito);
        model.addAttribute("erroresStock", erroresStock);
        model.addAttribute("hayErrorStock", hayErrorStock);
        return "carrito";
    }

    // Agregar al carrito
    @PostMapping("/carrito/agregar/{id}")
    public String agregarAlCarrito(@PathVariable Long id, HttpSession session) {
        Producto producto = productoService.findById(id).orElse(null);
        if (producto == null) return "redirect:/catalogo";

        List<ItemCarrito> carrito = (List<ItemCarrito>) session.getAttribute("carrito");
        if (carrito == null) carrito = new ArrayList<>();

        boolean encontrado = false;
        for (ItemCarrito item : carrito) {
            if (item.getProducto().getId().equals(id)) {
                if (item.getCantidad() < producto.getStock()) {
                    item.setCantidad(item.getCantidad() + 1);
                } else {
                    session.setAttribute("mensajeStock", "No hay más stock disponible para este producto.");
                }
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            if (producto.getStock() > 0) {
                carrito.add(new ItemCarrito(producto, 1));
            } else {
                session.setAttribute("mensajeStock", "No hay stock disponible para este producto.");
            }
        }

        session.setAttribute("carrito", carrito);

        return "redirect:/catalogo";
    }

    // Eliminar producto del carrito
    @GetMapping("/eliminar/{id}")
    public String eliminarDelCarrito(@PathVariable Long id, HttpSession session) {
        List<ItemCarrito> carrito = (List<ItemCarrito>) session.getAttribute("carrito");
        if (carrito != null) {
            carrito.removeIf(item -> item.getProducto().getId().equals(id));
            session.setAttribute("carrito", carrito);
        }
        return "redirect:/carrito";
    }

    // Aumentar cantidad
    @GetMapping("/aumentar/{id}")
    public String aumentarCantidad(@PathVariable Long id, HttpSession session) {
        List<ItemCarrito> carrito = (List<ItemCarrito>) session.getAttribute("carrito");
        if (carrito != null) {
            for (ItemCarrito item : carrito) {
                if (item.getProducto().getId().equals(id)) {
                    int stock = item.getProducto().getStock();
                    if (item.getCantidad() < stock) {
                        item.setCantidad(item.getCantidad() + 1);
                    } else {
                        session.setAttribute("mensajeStock", "No hay más stock disponible para este producto.");
                    }
                    break;
                }
            }
            session.setAttribute("carrito", carrito);
        }
        return "redirect:/carrito";
    }

    // Disminuir cantidad (manejo seguro)
    @GetMapping("/disminuir/{id}")
    public String disminuirCantidad(@PathVariable Long id, HttpSession session) {
        List<ItemCarrito> carrito = (List<ItemCarrito>) session.getAttribute("carrito");
        if (carrito != null) {
            carrito.removeIf(item -> {
                if (item.getProducto().getId().equals(id)) {
                    if (item.getCantidad() > 1) {
                        item.setCantidad(item.getCantidad() - 1);
                        return false;
                    }
                    return true; // se elimina si cantidad == 1
                }
                return false;
            });
            session.setAttribute("carrito", carrito);
        }
        return "redirect:/carrito";
    }

    // Vaciar carrito
    @GetMapping("/vaciar")
    public String vaciarCarrito(HttpSession session) {
        session.removeAttribute("carrito");
        return "redirect:/carrito";
    }

}

