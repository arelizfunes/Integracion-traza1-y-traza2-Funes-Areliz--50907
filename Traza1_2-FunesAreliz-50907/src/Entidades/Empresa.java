package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder


public class Empresa {
    private String Nombre;
    private String RazonSocial;
    private Integer cuit;
    private String Logo;
    private Long Id;

    @Builder.Default
    private Set<Sucursal> sucursales = new HashSet<>();

}
