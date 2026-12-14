package pe.com.calixtore.dto.form;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class FiguraForm {

    @NotNull
    private Integer idFranquicia;

    @NotNull
    private Integer idLinea;

    @NotBlank
    @Size(max = 150)
    private String nombre;

    @NotBlank
    @Size(max = 150)
    private String personaje;

    @NotBlank
    @Size(max = 20)
    private String escala;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal precio;

    @NotNull
    @PositiveOrZero
    private Integer stockActual;

    private String imagenUrl;

    @NotNull
    private Boolean estado = true;
}
