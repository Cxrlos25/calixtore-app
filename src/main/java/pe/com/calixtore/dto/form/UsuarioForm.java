package pe.com.calixtore.dto.form;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UsuarioForm {

    @NotNull
    private Integer idRol;

    @NotBlank
    @Size(max = 50)
    private String nombreUsuario;

    @NotBlank
    @Size(max = 255)
    private String clave;

    @NotBlank
    @Size(max = 150)
    private String nombreCompleto;

    @NotBlank
    @Email
    @Size(max = 150)
    private String correo;

    @NotNull
    private Boolean estado = true;
}
