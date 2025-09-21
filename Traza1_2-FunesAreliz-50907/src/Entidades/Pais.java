package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString

public class Pais {
    private String Nombre;

    @Builder.Default
    private Set<Provincia> provincias = new HashSet<>();
}

