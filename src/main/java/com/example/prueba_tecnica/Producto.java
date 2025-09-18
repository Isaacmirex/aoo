package com.example.prueba_tecnica;
import jakarta.persistence.*;
import lombok.Data; // Si usas Lombok

@Entity
@Table(name = "productos")
@Data // Lombok genera getters, setters, toString(), etc.
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private double precio;
    private int cantidad;
}