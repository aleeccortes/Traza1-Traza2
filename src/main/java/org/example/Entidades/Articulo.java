package org.example.Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@SuperBuilder
@Builder
public class Articulo {

    private String nombre;
    private Long identificador;
    private double precioVenta;
    private Sucursal sucursal;


}