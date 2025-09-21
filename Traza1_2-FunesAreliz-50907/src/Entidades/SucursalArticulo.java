package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@ToString(exclude = {"sucursal", "articulo"})
@EqualsAndHashCode(exclude = {"sucursal", "articulo"})

public class SucursalArticulo {
    private Long id;
    private Integer stock;
    private double precio;
    private Articulo articulo;
    private Sucursal sucursal;

}
