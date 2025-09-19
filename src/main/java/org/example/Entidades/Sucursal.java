package org.example.Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude  ="empresa")
@SuperBuilder
@Builder
public class Sucursal {
    private Long id;
    private String nombre;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private boolean esCasaMatriz;
    private Empresa empresa;
    private Domicilio domicilio;
    @Builder.Default
    private Set<Articulo> articulos=new HashSet<>();

    public void agregarArticulo(Articulo articulo) {
        articulos.add(articulo);
    }
}