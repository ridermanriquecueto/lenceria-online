package com.sportryder.lenceria.repository;

import com.sportryder.lenceria.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
	// Buscar productos destacados
	java.util.List<Producto> findByDestacadoTrue();

	// Buscar productos en oferta
	java.util.List<Producto> findByOfertaTrue();
}
