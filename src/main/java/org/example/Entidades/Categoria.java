package org.example.Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;
import org.example.Entidades.Articulo;

import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString

@SuperBuilder
public class Categoria {
    private Long id;
    private String denominacion;
    private boolean esInsumo;



    @Builder.Default
    private Set<Articulo> articulos = new HashSet<>();


    @Builder.Default
    private Set<org.example.Entidades.Categoria> subCategorias = new HashSet<>();

    private org.example.Entidades.Categoria categoriaPadre;

}

