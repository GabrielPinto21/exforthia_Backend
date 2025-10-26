package exforthia.backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "perfil")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Perfil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_servicio", nullable = false)
    private String nombreServicio;

    @Column(name = "referencia_perfil", nullable = false, unique = true)
    private String referenciaPerfil;

    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "numero_telefono")
    private String numeroTelefono;

    @Column(name = "correo")
    private String correo;

    @Column(name = "nombre_perfil", nullable = false)
    private String nombrePerfil;

    @Column(name = "apellido_perfil", nullable = false)
    private String apellidoPerfil;

    @Column(name = "fecha_nacimiento")
    private LocalDate fechaNacimiento;

    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
    }
}
