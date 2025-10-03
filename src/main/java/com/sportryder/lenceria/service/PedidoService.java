package com.sportryder.lenceria.service;

import com.sportryder.lenceria.model.Pedido;
import com.sportryder.lenceria.repository.PedidoDetalleRepository;
import com.sportryder.lenceria.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Importación crucial

import java.util.List;
import java.util.Optional; 

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepo;
    private final PedidoDetalleRepository detalleRepo;

    public PedidoService(PedidoRepository pedidoRepo, PedidoDetalleRepository detalleRepo) {
        this.pedidoRepo = pedidoRepo;
        this.detalleRepo = detalleRepo;
    }

    // 1. LISTAR TODOS
    public List<Pedido> findAll() {
        return pedidoRepo.findAll();
    }

    // 2. OBTENER POR ID (retorna Optional)
    public Optional<Pedido> findById(Long id) {
        return pedidoRepo.findById(id); 
    }

    // 3. GUARDAR PEDIDO Y DETALLES
    @Transactional // Garantiza que si un detalle falla, todo el pedido se revierte.
    public Pedido save(Pedido pedido) {
        Pedido pedidoGuardado = pedidoRepo.save(pedido);

        if (pedido.getDetalles() != null) {
            pedido.getDetalles().forEach(detalle -> {
                detalle.setPedido(pedidoGuardado); 
                detalleRepo.save(detalle);
            });
        }
        return pedidoGuardado;
    }

    // 4. ACTUALIZAR ESTADO
    public void actualizarEstado(Long id, String estado) {
        // Ejecuta el código solo si el Optional contiene un Pedido
        pedidoRepo.findById(id).ifPresent(pedido -> {
            pedido.setEstado(estado);
            pedidoRepo.save(pedido);
        });
    }

    // 5. ELIMINAR
    public void deleteById(Long id) {
        pedidoRepo.deleteById(id);
    }
}