package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Data
@SuperBuilder

public abstract class Articulo  {
    protected Long id;
    protected String denominacion;
    protected Double precioVenta;

    @Builder.Default
    protected Set<ImagenArticulo> imagenes = new HashSet<>();
    private Set<SucursalArticulo> SucArticulos = new HashSet<>();
    protected UnidadMedida unidadMedida;
    private Categoria categoria;

}