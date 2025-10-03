package com.sportryder.lenceria.repository;

import com.sportryder.lenceria.model.PedidoDetalle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Asumo que PedidoDetalle usa un Long como ID
@Repository
public interface PedidoDetalleRepository extends JpaRepository<PedidoDetalle, Long> {
    
}