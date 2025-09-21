package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString(exclude = "empresa")
@EqualsAndHashCode(exclude = "empresa")


public class Sucursal {
    private String Nombre;
    private LocalTime HorarioApertura;
    private LocalTime HorarioCierre;
    private boolean es_Casa_Matriz;
    private Domicilio domicilio;

    @Builder.Default
    private Set<SucursalArticulo> artSucursales = new HashSet<>();
    private Empresa empresa;

}