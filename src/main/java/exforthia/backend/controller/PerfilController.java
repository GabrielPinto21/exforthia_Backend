package exforthia.backend.controller;

import exforthia.backend.dto.PerfilDTO;
import exforthia.backend.service.PerfilService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perfiles")
@RequiredArgsConstructor
@Tag(name = "Perfiles", description = "API para gestión de perfiles")
public class PerfilController {

    private final PerfilService perfilService;

    @PostMapping
    @Operation(summary = "Crear un nuevo perfil")
    public ResponseEntity<PerfilDTO> crearPerfil(@Valid @RequestBody PerfilDTO perfilDTO) {
        PerfilDTO nuevoPerfil = perfilService.crearPerfil(perfilDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoPerfil);
    }

    @GetMapping
    @Operation(summary = "Obtener todos los perfiles")
    public ResponseEntity<List<PerfilDTO>> obtenerTodosLosPerfiles() {
        List<PerfilDTO> perfiles = perfilService.obtenerTodosLosPerfiles();
        return ResponseEntity.ok(perfiles);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un perfil por ID")
    public ResponseEntity<PerfilDTO> obtenerPerfilPorId(@PathVariable Long id) {
        PerfilDTO perfil = perfilService.obtenerPerfilPorId(id);
        return ResponseEntity.ok(perfil);
    }

    @GetMapping("/referencia/{referencia}")
    @Operation(summary = "Obtener un perfil por referencia")
    public ResponseEntity<PerfilDTO> obtenerPerfilPorReferencia(@PathVariable String referencia) {
        PerfilDTO perfil = perfilService.obtenerPerfilPorReferencia(referencia);
        return ResponseEntity.ok(perfil);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un perfil existente")
    public ResponseEntity<PerfilDTO> actualizarPerfil(
            @PathVariable Long id,
            @Valid @RequestBody PerfilDTO perfilDTO) {
        PerfilDTO perfilActualizado = perfilService.actualizarPerfil(id, perfilDTO);
        return ResponseEntity.ok(perfilActualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un perfil por ID")
    public ResponseEntity<Void> eliminarPerfil(@PathVariable Long id) {
        perfilService.eliminarPerfil(id);
        return ResponseEntity.noContent().build();
    }
}
