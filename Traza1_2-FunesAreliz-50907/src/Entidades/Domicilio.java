package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString(exclude = "localidad")
@EqualsAndHashCode(exclude = "localidad")

public class Domicilio {
    private String Calle;
    private Integer Numero;
    private Integer cp;

    private Sucursal sucursal;

    private Localidad localidad;
}