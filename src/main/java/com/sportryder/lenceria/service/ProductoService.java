package com.sportryder.lenceria.service; // <-- ¡ESTA LÍNEA ES CRÍTICA!

import com.sportryder.lenceria.model.Producto;
import com.sportryder.lenceria.repository.ProductoRepository; 
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductoService {
    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // --- Métodos CRUD Existentes ---
    
    // 1. LISTAR TODOS -> findAll
    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    // 2. GUARDAR -> save
    public Producto save(Producto producto) {
        return productoRepository.save(producto);
    }

    // 3. OBTENER POR ID -> findById (Retorna Optional)
    public Optional<Producto> findById(Long id) {
        return productoRepository.findById(id);
    }

    // 4. ELIMINAR -> deleteById
    public void deleteById(Long id) {
        productoRepository.deleteById(id);
    }

    // --- NUEVOS MÉTODOS PARA PROMOCIONES (Implementación de ejemplo) ---

    public List<Producto> findFeaturedProducts() {
        return productoRepository.findByDestacadoTrue();
    }

    public List<Producto> findOnSaleProducts() {
        return productoRepository.findByOfertaTrue();
    }
}
