package com.example.prueba_tecnica;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Con esto ya tienes métodos como save(), findById(), findAll(), deleteById(), etc.
}