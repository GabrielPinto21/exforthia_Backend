package exforthia.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerfilDTO {

    private Long id;

    @NotBlank(message = "El nombre del servicio es obligatorio")
    private String nombreServicio;

    @NotBlank(message = "La referencia del perfil es obligatoria")
    private String referenciaPerfil;

    private LocalDateTime fechaCreacion;

    private String numeroTelefono;

    @Email(message = "El correo debe ser válido")
    private String correo;

    @NotBlank(message = "El nombre del perfil es obligatorio")
    private String nombrePerfil;

    @NotBlank(message = "El apellido del perfil es obligatorio")
    private String apellidoPerfil;

    @Past(message = "La fecha de nacimiento debe ser en el pasado")
    private LocalDate fechaNacimiento;
}
