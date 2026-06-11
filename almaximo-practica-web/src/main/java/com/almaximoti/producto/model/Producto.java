package com.almaximoti.producto.model;


import jakarta.persistence.*;
import lombok.*;


@Entity
@Getter
@Setter
@ToString
@Builder
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "producto")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "producto_id")
    private Integer productoId;
    @Column(name = "clave")
    private String clave;
    @Column(name = "precio_compra")
    private Float precioCompra;
    @Column(name = "precio_venta")
    private Float precioVenta;
    @Column(name = "existencia")
    private Integer existencia;
    @Column(name = "active")
    @Enumerated(EnumType.STRING)
    private StatusProducto active;


}//class
