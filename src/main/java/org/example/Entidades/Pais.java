package org.example.Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;
import org.example.Entidades.Provincia;

import java.util.HashSet;
import java.util.Set;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
@Builder
public class Pais {
    private Long id;
    private String nombre;
    @Builder.Default
    private Set<Provincia> provincias = new HashSet<>();

    @Override
    public String toString() {
        return "Pais{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}